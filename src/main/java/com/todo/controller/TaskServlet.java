package com.todo.controller;

import com.todo.dao.TaskDAO;
import com.todo.model.Task;
import com.todo.model.User;
import com.todo.util.ValidationUtil;
import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Optional;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/tasks/*")
public class TaskServlet extends HttpServlet {
    private final TaskDAO taskDAO = new TaskDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = path(req);
        try {
            if ("/add".equals(action)) {
                req.setAttribute("task", new Task());
                req.setAttribute("formAction", "add");
                req.getRequestDispatcher("/WEB-INF/views/task-form.jsp").forward(req, resp);
            } else if ("/edit".equals(action)) {
                showEdit(req, resp);
            } else {
                list(req, resp);
            }
        } catch (SQLException e) {
            throw new ServletException("Task request failed", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = path(req);
        try {
            if ("/add".equals(action)) create(req, resp);
            else if ("/edit".equals(action)) update(req, resp);
            else if ("/delete".equals(action)) delete(req, resp);
            else if ("/status".equals(action)) status(req, resp);
            else resp.sendError(HttpServletResponse.SC_NOT_FOUND);
        } catch (SQLException e) {
            throw new ServletException("Task update failed", e);
        }
    }

    private void list(HttpServletRequest req, HttpServletResponse resp) throws SQLException, ServletException, IOException {
        User user = currentUser(req);
        String status = req.getParameter("status");
        if ("pending".equals(req.getParameter("view"))) status = "Pending";
        if ("completed".equals(req.getParameter("view"))) status = "Completed";
        req.setAttribute("tasks", taskDAO.findTasks(user.getUserId(), req.getParameter("search"), req.getParameter("priority"), status, req.getParameter("due"), req.getParameter("sort")));
        req.getRequestDispatcher("/WEB-INF/views/tasks.jsp").forward(req, resp);
    }

    private void showEdit(HttpServletRequest req, HttpServletResponse resp) throws SQLException, IOException, ServletException {
        Optional<Task> task = taskDAO.findByIdForUser(parseId(req), currentUser(req).getUserId());
        if (!task.isPresent()) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }
        req.setAttribute("task", task.get());
        req.setAttribute("formAction", "edit");
        req.getRequestDispatcher("/WEB-INF/views/task-form.jsp").forward(req, resp);
    }

    private void create(HttpServletRequest req, HttpServletResponse resp) throws SQLException, IOException, ServletException {
        Task task = buildTask(req);
        task.setUserId(currentUser(req).getUserId());
        String error = validate(task);
        if (error != null) {
            req.setAttribute("error", error);
            req.setAttribute("task", task);
            req.setAttribute("formAction", "add");
            req.getRequestDispatcher("/WEB-INF/views/task-form.jsp").forward(req, resp);
            return;
        }
        taskDAO.create(task);
        req.getSession().setAttribute("flash", "Task added successfully.");
        resp.sendRedirect(req.getContextPath() + "/tasks");
    }

    private void update(HttpServletRequest req, HttpServletResponse resp) throws SQLException, IOException, ServletException {
        Task task = buildTask(req);
        task.setTaskId(parseId(req));
        task.setUserId(currentUser(req).getUserId());
        String error = validate(task);
        if (error != null) {
            req.setAttribute("error", error);
            req.setAttribute("task", task);
            req.setAttribute("formAction", "edit");
            req.getRequestDispatcher("/WEB-INF/views/task-form.jsp").forward(req, resp);
            return;
        }
        if (!taskDAO.update(task)) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }
        req.getSession().setAttribute("flash", "Task updated successfully.");
        resp.sendRedirect(req.getContextPath() + "/tasks");
    }

    private void delete(HttpServletRequest req, HttpServletResponse resp) throws SQLException, IOException {
        taskDAO.delete(parseId(req), currentUser(req).getUserId());
        req.getSession().setAttribute("flash", "Task deleted successfully.");
        resp.sendRedirect(req.getContextPath() + "/tasks");
    }

    private void status(HttpServletRequest req, HttpServletResponse resp) throws SQLException, IOException {
        String status = "Completed".equals(req.getParameter("status")) ? "Completed" : "Pending";
        taskDAO.updateStatus(parseId(req), currentUser(req).getUserId(), status);
        resp.sendRedirect(req.getHeader("Referer") != null ? req.getHeader("Referer") : req.getContextPath() + "/tasks");
    }

    private Task buildTask(HttpServletRequest req) {
        Task task = new Task();
        task.setTaskTitle(ValidationUtil.clean(req.getParameter("title")));
        task.setTaskDescription(ValidationUtil.clean(req.getParameter("description")));
        task.setPriorityLevel(req.getParameter("priority"));
        task.setCategory(req.getParameter("category"));
        task.setCompletionStatus("Completed".equals(req.getParameter("status")) ? "Completed" : "Pending");
        try { task.setDueDate(LocalDate.parse(req.getParameter("dueDate"))); } catch (DateTimeParseException | NullPointerException ignored) { }
        return task;
    }

    private String validate(Task task) {
        if (ValidationUtil.isBlank(task.getTaskTitle())) return "Task title is required.";
        if (ValidationUtil.isBlank(task.getPriorityLevel())) return "Priority is required.";
        if (task.getDueDate() == null) return "Due date is required.";
        return null;
    }

    private int parseId(HttpServletRequest req) { return Integer.parseInt(req.getParameter("id")); }
    private String path(HttpServletRequest req) { return req.getPathInfo() == null ? "/" : req.getPathInfo(); }
    private User currentUser(HttpServletRequest req) { return (User) req.getSession().getAttribute("user"); }
}
