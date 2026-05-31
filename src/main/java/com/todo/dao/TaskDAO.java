package com.todo.dao;

import com.todo.model.DashboardStats;
import com.todo.model.Task;
import com.todo.util.DatabaseUtil;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class TaskDAO {
    public List<Task> findTasks(int userId, String search, String priority, String status, String dueFilter, String sort) throws SQLException {
        StringBuilder sql = new StringBuilder("SELECT * FROM tasks WHERE user_id = ?");
        List<Object> params = new ArrayList<>();
        params.add(userId);
        if (search != null && !search.trim().isEmpty()) {
            sql.append(" AND (task_title LIKE ? OR task_description LIKE ?)");
            params.add("%" + search.trim() + "%");
            params.add("%" + search.trim() + "%");
        }
        if (priority != null && !priority.isEmpty()) {
            sql.append(" AND priority_level = ?");
            params.add(priority);
        }
        if (status != null && !status.isEmpty()) {
            sql.append(" AND completion_status = ?");
            params.add(status);
        }
        LocalDate today = LocalDate.now();
        if ("today".equals(dueFilter)) {
            sql.append(" AND due_date = ?");
            params.add(Date.valueOf(today));
        } else if ("overdue".equals(dueFilter)) {
            sql.append(" AND due_date < ? AND completion_status <> 'Completed'");
            params.add(Date.valueOf(today));
        }
        sql.append(orderBy(sort));
        try (Connection connection = DatabaseUtil.getConnection(); PreparedStatement ps = connection.prepareStatement(sql.toString())) {
            bind(ps, params);
            try (ResultSet rs = ps.executeQuery()) {
                List<Task> tasks = new ArrayList<>();
                while (rs.next()) tasks.add(map(rs));
                return tasks;
            }
        }
    }

    public List<Task> recentTasks(int userId, int limit) throws SQLException {
        String sql = "SELECT * FROM tasks WHERE user_id = ? ORDER BY updated_at DESC LIMIT ?";
        try (Connection connection = DatabaseUtil.getConnection(); PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setInt(2, limit);
            try (ResultSet rs = ps.executeQuery()) {
                List<Task> tasks = new ArrayList<>();
                while (rs.next()) tasks.add(map(rs));
                return tasks;
            }
        }
    }

    public boolean create(Task task) throws SQLException {
        String sql = "INSERT INTO tasks (user_id, task_title, task_description, priority_level, category, due_date, completion_status) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection connection = DatabaseUtil.getConnection(); PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, task.getUserId());
            ps.setString(2, task.getTaskTitle());
            ps.setString(3, task.getTaskDescription());
            ps.setString(4, task.getPriorityLevel());
            ps.setString(5, task.getCategory());
            ps.setDate(6, Date.valueOf(task.getDueDate()));
            ps.setString(7, task.getCompletionStatus());
            return ps.executeUpdate() == 1;
        }
    }

    public Optional<Task> findByIdForUser(int taskId, int userId) throws SQLException {
        String sql = "SELECT * FROM tasks WHERE task_id = ? AND user_id = ?";
        try (Connection connection = DatabaseUtil.getConnection(); PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, taskId);
            ps.setInt(2, userId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(map(rs)) : Optional.empty();
            }
        }
    }

    public boolean update(Task task) throws SQLException {
        String sql = "UPDATE tasks SET task_title = ?, task_description = ?, priority_level = ?, category = ?, due_date = ?, completion_status = ? WHERE task_id = ? AND user_id = ?";
        try (Connection connection = DatabaseUtil.getConnection(); PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, task.getTaskTitle());
            ps.setString(2, task.getTaskDescription());
            ps.setString(3, task.getPriorityLevel());
            ps.setString(4, task.getCategory());
            ps.setDate(5, Date.valueOf(task.getDueDate()));
            ps.setString(6, task.getCompletionStatus());
            ps.setInt(7, task.getTaskId());
            ps.setInt(8, task.getUserId());
            return ps.executeUpdate() == 1;
        }
    }

    public boolean updateStatus(int taskId, int userId, String status) throws SQLException {
        String sql = "UPDATE tasks SET completion_status = ? WHERE task_id = ? AND user_id = ?";
        try (Connection connection = DatabaseUtil.getConnection(); PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, taskId);
            ps.setInt(3, userId);
            return ps.executeUpdate() == 1;
        }
    }

    public boolean delete(int taskId, int userId) throws SQLException {
        String sql = "DELETE FROM tasks WHERE task_id = ? AND user_id = ?";
        try (Connection connection = DatabaseUtil.getConnection(); PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, taskId);
            ps.setInt(2, userId);
            return ps.executeUpdate() == 1;
        }
    }

    public DashboardStats getStats(int userId) throws SQLException {
        DashboardStats stats = new DashboardStats();
        String sql = "SELECT COUNT(*) total, SUM(completion_status='Pending') pending, SUM(completion_status='Completed') completed, " +
                "SUM(priority_level='High') high_priority, SUM(due_date = CURRENT_DATE()) due_today, " +
                "SUM(due_date < CURRENT_DATE() AND completion_status <> 'Completed') overdue FROM tasks WHERE user_id = ?";
        try (Connection connection = DatabaseUtil.getConnection(); PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    stats.setTotalTasks(rs.getInt("total"));
                    stats.setPendingTasks(rs.getInt("pending"));
                    stats.setCompletedTasks(rs.getInt("completed"));
                    stats.setHighPriorityTasks(rs.getInt("high_priority"));
                    stats.setDueTodayTasks(rs.getInt("due_today"));
                    stats.setOverdueTasks(rs.getInt("overdue"));
                }
            }
        }
        stats.setPriorityDistribution(priorityCounts(userId));
        return stats;
    }

    private Map<String, Integer> priorityCounts(int userId) throws SQLException {
        Map<String, Integer> counts = new LinkedHashMap<>();
        counts.put("High", 0); counts.put("Medium", 0); counts.put("Low", 0);
        String sql = "SELECT priority_level, COUNT(*) count FROM tasks WHERE user_id = ? GROUP BY priority_level";
        try (Connection connection = DatabaseUtil.getConnection(); PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) counts.put(rs.getString("priority_level"), rs.getInt("count"));
            }
        }
        return counts;
    }

    private String orderBy(String sort) {
        if ("oldest".equals(sort)) return " ORDER BY created_at ASC";
        if ("dueDate".equals(sort)) return " ORDER BY due_date ASC, priority_level ASC";
        if ("priority".equals(sort)) return " ORDER BY FIELD(priority_level, 'High', 'Medium', 'Low'), due_date ASC";
        return " ORDER BY created_at DESC";
    }

    private void bind(PreparedStatement ps, List<Object> params) throws SQLException {
        for (int i = 0; i < params.size(); i++) ps.setObject(i + 1, params.get(i));
    }

    private Task map(ResultSet rs) throws SQLException {
        Task task = new Task();
        task.setTaskId(rs.getInt("task_id"));
        task.setUserId(rs.getInt("user_id"));
        task.setTaskTitle(rs.getString("task_title"));
        task.setTaskDescription(rs.getString("task_description"));
        task.setPriorityLevel(rs.getString("priority_level"));
        task.setCategory(rs.getString("category"));
        Date dueDate = rs.getDate("due_date");
        if (dueDate != null) task.setDueDate(dueDate.toLocalDate());
        task.setCompletionStatus(rs.getString("completion_status"));
        Timestamp createdAt = rs.getTimestamp("created_at");
        if (createdAt != null) task.setCreatedAt(createdAt.toLocalDateTime());
        Timestamp updatedAt = rs.getTimestamp("updated_at");
        if (updatedAt != null) task.setUpdatedAt(updatedAt.toLocalDateTime());
        return task;
    }
}
