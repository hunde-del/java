package com.todo.controller;

import com.todo.dao.UserDAO;
import com.todo.model.User;
import com.todo.util.PasswordUtil;
import com.todo.util.ValidationUtil;
import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String fullName = ValidationUtil.clean(req.getParameter("fullName"));
        String username = ValidationUtil.clean(req.getParameter("username"));
        String email = ValidationUtil.clean(req.getParameter("email"));
        String password = req.getParameter("password");
        String confirmPassword = req.getParameter("confirmPassword");
        try {
            String error = validate(fullName, username, email, password, confirmPassword);
            if (error != null) {
                req.setAttribute("error", error);
                doGet(req, resp);
                return;
            }
            User user = new User();
            user.setFullName(fullName);
            user.setUsername(username);
            user.setEmail(email);
            user.setPasswordHash(PasswordUtil.hashPassword(password));
            userDAO.create(user);
            req.setAttribute("success", "Account created successfully. Please log in.");
            req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException("Registration failed", e);
        }
    }

    private String validate(String fullName, String username, String email, String password, String confirmPassword) throws SQLException {
        if (ValidationUtil.isBlank(fullName) || ValidationUtil.isBlank(username) || ValidationUtil.isBlank(email) || ValidationUtil.isBlank(password)) return "All fields are required.";
        if (!ValidationUtil.isValidEmail(email)) return "Enter a valid email address.";
        if (!ValidationUtil.isStrongPassword(password)) return "Password must be at least 8 characters and include uppercase, lowercase, number, and symbol.";
        if (!password.equals(confirmPassword)) return "Passwords do not match.";
        if (userDAO.usernameExists(username)) return "Username is already taken.";
        if (userDAO.emailExists(email)) return "Email is already registered.";
        return null;
    }
}
