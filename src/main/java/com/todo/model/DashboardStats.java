package com.todo.model;

import java.util.LinkedHashMap;
import java.util.Map;

public class DashboardStats {
    private int totalTasks;
    private int pendingTasks;
    private int completedTasks;
    private int highPriorityTasks;
    private int dueTodayTasks;
    private int overdueTasks;
    private Map<String, Integer> priorityDistribution = new LinkedHashMap<>();

    public int getTotalTasks() { return totalTasks; }
    public void setTotalTasks(int totalTasks) { this.totalTasks = totalTasks; }
    public int getPendingTasks() { return pendingTasks; }
    public void setPendingTasks(int pendingTasks) { this.pendingTasks = pendingTasks; }
    public int getCompletedTasks() { return completedTasks; }
    public void setCompletedTasks(int completedTasks) { this.completedTasks = completedTasks; }
    public int getHighPriorityTasks() { return highPriorityTasks; }
    public void setHighPriorityTasks(int highPriorityTasks) { this.highPriorityTasks = highPriorityTasks; }
    public int getDueTodayTasks() { return dueTodayTasks; }
    public void setDueTodayTasks(int dueTodayTasks) { this.dueTodayTasks = dueTodayTasks; }
    public int getOverdueTasks() { return overdueTasks; }
    public void setOverdueTasks(int overdueTasks) { this.overdueTasks = overdueTasks; }
    public int getCompletionPercentage() { return totalTasks == 0 ? 0 : Math.round((completedTasks * 100f) / totalTasks); }
    public Map<String, Integer> getPriorityDistribution() { return priorityDistribution; }
    public void setPriorityDistribution(Map<String, Integer> priorityDistribution) { this.priorityDistribution = priorityDistribution; }
}
