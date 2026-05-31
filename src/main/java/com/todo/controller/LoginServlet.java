package com.todo.controller;

import com.todo.dao.UserDAO;
import com.todo.model.User;
import com.todo.util.ValidationUtil;
import java.io.IOException;
import java.sql.SQLException;
import java.util.Optional;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String usernameOrEmail = ValidationUtil.clean(req.getParameter("usernameOrEmail"));
        String password = req.getParameter("password");
        if (ValidationUtil.isBlank(usernameOrEmail) || ValidationUtil.isBlank(password)) {
            req.setAttribute("error", "Username/email and password are required.");
            doGet(req, resp);
            return;
        }
        try {
            Optional<User> user = userDAO.authenticate(usernameOrEmail, password);
            if (user.isPresent()) {
                HttpSession oldSession = req.getSession(false);
                if (oldSession != null) oldSession.invalidate();
                HttpSession session = req.getSession(true);
                session.setAttribute("user", user.get());
                session.setMaxInactiveInterval(30 * 60);
                resp.sendRedirect(req.getContextPath() + "/dashboard");
            } else {
                req.setAttribute("error", "Invalid login credentials.");
                doGet(req, resp);
            }
        } catch (SQLException e) {
            throw new ServletException("Login failed", e);
        }
    }
}
