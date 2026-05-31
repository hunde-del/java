package com.todo.controller;

import com.todo.dao.UserDAO;
import com.todo.model.User;
import com.todo.util.PasswordUtil;
import com.todo.util.ValidationUtil;
import java.io.IOException;
import java.sql.SQLException;
import java.util.Optional;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/profile")
public class ProfileServlet extends HttpServlet {
    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/profile.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        try {
            if ("password".equals(action)) changePassword(req, resp);
            else updateProfile(req, resp);
        } catch (SQLException e) {
            throw new ServletException("Profile update failed", e);
        }
    }

    private void updateProfile(HttpServletRequest req, HttpServletResponse resp) throws SQLException, IOException, ServletException {
        User current = (User) req.getSession().getAttribute("user");
        String fullName = ValidationUtil.clean(req.getParameter("fullName"));
        String email = ValidationUtil.clean(req.getParameter("email"));
        if (ValidationUtil.isBlank(fullName) || !ValidationUtil.isValidEmail(email)) {
            req.setAttribute("error", "Full name and a valid email are required.");
            doGet(req, resp);
            return;
        }
        if (userDAO.emailExistsForOtherUser(email, current.getUserId())) {
            req.setAttribute("error", "Email is already used by another account.");
            doGet(req, resp);
            return;
        }
        Optional<User> existing = userDAO.findById(current.getUserId());
        if (!existing.isPresent()) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }
        current.setFullName(fullName);
        current.setEmail(email);
        userDAO.updateProfile(current);
        req.getSession().setAttribute("user", current);
        req.setAttribute("success", "Profile updated successfully.");
        doGet(req, resp);
    }

    private void changePassword(HttpServletRequest req, HttpServletResponse resp) throws SQLException, IOException, ServletException {
        User current = (User) req.getSession().getAttribute("user");
        String currentPassword = req.getParameter("currentPassword");
        String newPassword = req.getParameter("newPassword");
        String confirmPassword = req.getParameter("confirmPassword");
        Optional<User> fresh = userDAO.findById(current.getUserId());
        if (!fresh.isPresent() || !PasswordUtil.verifyPassword(currentPassword, fresh.get().getPasswordHash())) {
            req.setAttribute("error", "Current password is incorrect.");
            doGet(req, resp);
            return;
        }
        if (!ValidationUtil.isStrongPassword(newPassword) || !newPassword.equals(confirmPassword)) {
            req.setAttribute("error", "New password must be strong and match the confirmation.");
            doGet(req, resp);
            return;
        }
        userDAO.updatePassword(current.getUserId(), PasswordUtil.hashPassword(newPassword));
        req.setAttribute("success", "Password changed successfully.");
        doGet(req, resp);
    }
}
