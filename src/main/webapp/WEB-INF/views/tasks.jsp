<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<c:set var="pageTitle" value="Tasks" /><c:set var="active" value="tasks" />
<%@ include file="includes/header.jsp" %>
<div class="container-fluid p-4">
  <div class="row g-4">
    <div class="col-lg-3"><%@ include file="includes/sidebar.jsp" %></div>
    <main class="col-lg-9">
      <div class="d-flex flex-wrap justify-content-between align-items-center gap-3 mb-4"><div><h1 class="h3 fw-bold">Task Management</h1><p class="text-muted mb-0">Search, filter, sort, edit, and complete your tasks.</p></div><a class="btn btn-primary rounded-pill px-4" href="${pageContext.request.contextPath}/tasks/add"><i class="bi bi-plus-lg"></i> Add Task</a></div>
      <c:if test="${not empty sessionScope.flash}"><div class="alert alert-success"><c:out value="${sessionScope.flash}" /></div><c:remove var="flash" scope="session" /></c:if>
      <div class="app-card p-4 mb-4">
        <form class="row g-3 align-items-end" method="get" action="${pageContext.request.contextPath}/tasks">
          <div class="col-md-4"><label class="form-label fw-semibold">Search</label><input class="form-control" name="search" value="${fn:escapeXml(param.search)}" placeholder="Title or description"></div>
          <div class="col-md-2"><label class="form-label fw-semibold">Priority</label><select class="form-select" name="priority"><option value="">All</option><option ${param.priority == 'High' ? 'selected' : ''}>High</option><option ${param.priority == 'Medium' ? 'selected' : ''}>Medium</option><option ${param.priority == 'Low' ? 'selected' : ''}>Low</option></select></div>
          <div class="col-md-2"><label class="form-label fw-semibold">Status</label><select class="form-select" name="status"><option value="">All</option><option ${param.status == 'Pending' ? 'selected' : ''}>Pending</option><option ${param.status == 'Completed' ? 'selected' : ''}>Completed</option></select></div>
          <div class="col-md-2"><label class="form-label fw-semibold">Due</label><select class="form-select" name="due"><option value="">Any</option><option value="today" ${param.due == 'today' ? 'selected' : ''}>Today</option><option value="overdue" ${param.due == 'overdue' ? 'selected' : ''}>Overdue</option></select></div>
          <div class="col-md-2"><label class="form-label fw-semibold">Sort</label><select class="form-select" name="sort"><option value="newest">Newest</option><option value="oldest" ${param.sort == 'oldest' ? 'selected' : ''}>Oldest</option><option value="dueDate" ${param.sort == 'dueDate' ? 'selected' : ''}>Due Date</option><option value="priority" ${param.sort == 'priority' ? 'selected' : ''}>Priority</option></select></div>
          <div class="col-12 d-flex gap-2"><button class="btn btn-primary rounded-pill px-4" type="submit">Apply Filters</button><a class="btn btn-outline-secondary rounded-pill px-4" href="${pageContext.request.contextPath}/tasks">Reset</a></div>
        </form>
      </div>
      <div class="app-card p-0 overflow-hidden">
        <div class="table-responsive">
          <table class="table align-middle table-hover mb-0">
            <thead class="table-light"><tr><th>ID</th><th>Title</th><th>Description</th><th>Priority</th><th>Category</th><th>Due Date</th><th>Status</th><th>Created</th><th class="text-end">Actions</th></tr></thead>
            <tbody>
            <c:forEach items="${tasks}" var="task">
              <tr>
                <td>#${task.taskId}</td><td class="fw-semibold"><c:out value="${task.taskTitle}" /></td><td><span class="d-inline-block text-truncate" style="max-width: 220px;"><c:out value="${task.taskDescription}" /></span></td>
                <td><span class="badge rounded-pill priority-${task.priorityLevel}">${task.priorityLevel}</span></td><td><c:out value="${task.category}" /></td><td>${task.dueDate}</td><td><span class="badge rounded-pill status-${task.completionStatus}">${task.completionStatus}</span></td><td>${task.createdAt.toLocalDate()}</td>
                <td class="text-end">
                  <form class="d-inline" method="post" action="${pageContext.request.contextPath}/tasks/status"><input type="hidden" name="id" value="${task.taskId}"><input type="hidden" name="status" value="${task.completionStatus == 'Completed' ? 'Pending' : 'Completed'}"><button class="btn btn-sm btn-soft rounded-pill" title="Toggle status"><i class="bi bi-arrow-repeat"></i></button></form>
                  <a class="btn btn-sm btn-outline-primary rounded-pill" href="${pageContext.request.contextPath}/tasks/edit?id=${task.taskId}"><i class="bi bi-pencil"></i></a>
                  <button class="btn btn-sm btn-outline-danger rounded-pill" data-bs-toggle="modal" data-bs-target="#deleteModal" data-delete-id="${task.taskId}" data-delete-title="${fn:escapeXml(task.taskTitle)}"><i class="bi bi-trash"></i></button>
                </td>
              </tr>
            </c:forEach>
            <c:if test="${empty tasks}"><tr><td colspan="9"><div class="empty-state m-3">No tasks matched your criteria.</div></td></tr></c:if>
            </tbody>
          </table>
        </div>
        <div class="p-3 border-top text-muted small">Showing ${tasks.size()} task(s). Pagination-ready responsive table.</div>
      </div>
    </main>
  </div>
</div>
<div class="modal fade" id="deleteModal" tabindex="-1" aria-hidden="true"><div class="modal-dialog modal-dialog-centered"><div class="modal-content border-0 rounded-4"><div class="modal-header"><h5 class="modal-title">Delete Task</h5><button class="btn-close" data-bs-dismiss="modal"></button></div><form method="post" action="${pageContext.request.contextPath}/tasks/delete"><div class="modal-body"><input type="hidden" id="deleteTaskId" name="id"><p>Are you sure you want to delete <strong id="deleteTaskTitle"></strong>?</p><p class="text-muted mb-0">This action cannot be undone.</p></div><div class="modal-footer"><button class="btn btn-outline-secondary rounded-pill" data-bs-dismiss="modal" type="button">Cancel</button><button class="btn btn-danger rounded-pill" type="submit">Delete</button></div></form></div></div></div>
<%@ include file="includes/footer.jsp" %>
