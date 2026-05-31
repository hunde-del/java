<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="Dashboard" /><c:set var="active" value="dashboard" />
<%@ include file="includes/header.jsp" %>
<div class="container-fluid p-4">
  <div class="row g-4">
    <div class="col-lg-3"><%@ include file="includes/sidebar.jsp" %></div>
    <main class="col-lg-9">
      <div class="d-flex flex-wrap justify-content-between align-items-center mb-4 gap-3">
        <div><h1 class="h3 fw-bold mb-1">Productivity Dashboard</h1><p class="text-muted mb-0">Monitor deadlines, priorities, and recent progress.</p></div>
        <a href="${pageContext.request.contextPath}/tasks/add" class="btn btn-primary rounded-pill px-4"><i class="bi bi-plus-lg me-1"></i>Add New Task</a>
      </div>
      <div class="row g-3 mb-4">
        <c:set var="cards" value="Total Tasks:${stats.totalTasks}:bi-kanban:primary,Pending:${stats.pendingTasks}:bi-hourglass-split:warning,Completed:${stats.completedTasks}:bi-check2-circle:success,High Priority:${stats.highPriorityTasks}:bi-exclamation-triangle:danger,Due Today:${stats.dueTodayTasks}:bi-calendar-event:info,Overdue:${stats.overdueTasks}:bi-alarm:dark" />
        <div class="col-md-4 col-xl-2"><div class="card stat-card p-3"><div class="icon-circle bg-primary-subtle text-primary mb-3"><i class="bi bi-kanban"></i></div><small class="text-muted">Total Tasks</small><h2 class="fw-bold">${stats.totalTasks}</h2></div></div>
        <div class="col-md-4 col-xl-2"><div class="card stat-card p-3"><div class="icon-circle bg-warning-subtle text-warning mb-3"><i class="bi bi-hourglass-split"></i></div><small class="text-muted">Pending</small><h2 class="fw-bold">${stats.pendingTasks}</h2></div></div>
        <div class="col-md-4 col-xl-2"><div class="card stat-card p-3"><div class="icon-circle bg-success-subtle text-success mb-3"><i class="bi bi-check2-circle"></i></div><small class="text-muted">Completed</small><h2 class="fw-bold">${stats.completedTasks}</h2></div></div>
        <div class="col-md-4 col-xl-2"><div class="card stat-card p-3"><div class="icon-circle bg-danger-subtle text-danger mb-3"><i class="bi bi-exclamation-triangle"></i></div><small class="text-muted">High Priority</small><h2 class="fw-bold">${stats.highPriorityTasks}</h2></div></div>
        <div class="col-md-4 col-xl-2"><div class="card stat-card p-3"><div class="icon-circle bg-info-subtle text-info mb-3"><i class="bi bi-calendar-event"></i></div><small class="text-muted">Due Today</small><h2 class="fw-bold">${stats.dueTodayTasks}</h2></div></div>
        <div class="col-md-4 col-xl-2"><div class="card stat-card p-3"><div class="icon-circle bg-dark-subtle text-dark mb-3"><i class="bi bi-alarm"></i></div><small class="text-muted">Overdue</small><h2 class="fw-bold">${stats.overdueTasks}</h2></div></div>
      </div>
      <div class="row g-4 mb-4">
        <div class="col-xl-7"><div class="app-card p-4 h-100"><h2 class="h5 fw-bold">Completion Progress</h2><div class="progress my-4" style="height: 18px;"><div class="progress-bar bg-success" style="width: ${stats.completionPercentage}%">${stats.completionPercentage}%</div></div><div class="row text-center"><div class="col"><strong>${stats.completedTasks}</strong><br><small class="text-muted">Done</small></div><div class="col"><strong>${stats.pendingTasks}</strong><br><small class="text-muted">Remaining</small></div></div></div></div>
        <div class="col-xl-5"><div class="app-card p-4 h-100"><h2 class="h5 fw-bold">Priority Distribution</h2><c:forEach items="${stats.priorityDistribution}" var="entry"><div class="mb-3"><div class="d-flex justify-content-between"><span>${entry.key}</span><span>${entry.value}</span></div><div class="progress"><div class="progress-bar" style="width: ${stats.totalTasks == 0 ? 0 : (entry.value * 100 / stats.totalTasks)}%"></div></div></div></c:forEach></div></div>
      </div>
      <div class="app-card p-4">
        <div class="d-flex justify-content-between align-items-center mb-3"><h2 class="h5 fw-bold mb-0">Recent Activities</h2><a href="${pageContext.request.contextPath}/tasks" class="btn btn-soft btn-sm rounded-pill">View All</a></div>
        <c:choose><c:when test="${empty recentTasks}"><div class="empty-state">No recent tasks yet. Create your first task to start tracking work.</div></c:when><c:otherwise><div class="list-group list-group-flush"><c:forEach items="${recentTasks}" var="task"><a class="list-group-item list-group-item-action d-flex justify-content-between align-items-center" href="${pageContext.request.contextPath}/tasks/edit?id=${task.taskId}"><span><strong><c:out value="${task.taskTitle}" /></strong><br><small class="text-muted"><c:out value="${task.category}" /> • Due ${task.dueDate}</small></span><span class="badge status-${task.completionStatus}">${task.completionStatus}</span></a></c:forEach></div></c:otherwise></c:choose>
      </div>
      <div class="row g-3 mt-1"><div class="col-md-3"><a class="btn btn-soft w-100 rounded-4 p-3" href="${pageContext.request.contextPath}/tasks/add">Add New Task</a></div><div class="col-md-3"><a class="btn btn-soft w-100 rounded-4 p-3" href="${pageContext.request.contextPath}/tasks">View All Tasks</a></div><div class="col-md-3"><a class="btn btn-soft w-100 rounded-4 p-3" href="${pageContext.request.contextPath}/tasks?due=today">Today's Tasks</a></div><div class="col-md-3"><a class="btn btn-soft w-100 rounded-4 p-3" href="${pageContext.request.contextPath}/tasks?view=completed">Completed Tasks</a></div></div>
    </main>
  </div>
</div>
<%@ include file="includes/footer.jsp" %>
