<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<c:set var="pageTitle" value="Task Form" /><c:set var="active" value="${formAction == 'add' ? 'add' : 'tasks'}" />
<%@ include file="includes/header.jsp" %>
<div class="container-fluid p-4"><div class="row g-4"><div class="col-lg-3"><%@ include file="includes/sidebar.jsp" %></div><main class="col-lg-9">
  <div class="mb-4"><h1 class="h3 fw-bold"><c:out value="${formAction == 'add' ? 'Add New Task' : 'Edit Task'}" /></h1><p class="text-muted">Capture the details, priority, category, due date, and status.</p></div>
  <div class="app-card p-4 p-lg-5">
    <c:if test="${not empty error}"><div class="alert alert-danger"><c:out value="${error}" /></div></c:if>
    <form method="post" action="${pageContext.request.contextPath}/tasks/${formAction}">
      <c:if test="${formAction == 'edit'}"><input type="hidden" name="id" value="${task.taskId}"></c:if>
      <div class="row g-4">
        <div class="col-md-8"><label class="form-label fw-semibold">Task Title</label><input class="form-control" name="title" value="${fn:escapeXml(task.taskTitle)}" required maxlength="150"></div>
        <div class="col-md-4"><label class="form-label fw-semibold">Due Date</label><input class="form-control" type="date" name="dueDate" value="${task.dueDate}" required></div>
        <div class="col-12"><label class="form-label fw-semibold">Detailed Description</label><textarea class="form-control" name="description" rows="5" maxlength="2000"><c:out value="${task.taskDescription}" /></textarea></div>
        <div class="col-md-4"><label class="form-label fw-semibold">Priority Level</label><select class="form-select" name="priority" required><option value="High" ${task.priorityLevel == 'High' ? 'selected' : ''}>High</option><option value="Medium" ${task.priorityLevel == 'Medium' || empty task.priorityLevel ? 'selected' : ''}>Medium</option><option value="Low" ${task.priorityLevel == 'Low' ? 'selected' : ''}>Low</option></select></div>
        <div class="col-md-4"><label class="form-label fw-semibold">Category</label><select class="form-select" name="category"><option ${task.category == 'Personal' ? 'selected' : ''}>Personal</option><option ${task.category == 'Work' ? 'selected' : ''}>Work</option><option ${task.category == 'Study' ? 'selected' : ''}>Study</option><option ${task.category == 'Other' || empty task.category ? 'selected' : ''}>Other</option></select></div>
        <div class="col-md-4"><label class="form-label fw-semibold">Completion Status</label><select class="form-select" name="status"><option value="Pending" ${task.completionStatus == 'Pending' || empty task.completionStatus ? 'selected' : ''}>Pending</option><option value="Completed" ${task.completionStatus == 'Completed' ? 'selected' : ''}>Completed</option></select></div>
      </div>
      <div class="d-flex gap-2 mt-4"><button class="btn btn-primary rounded-pill px-4" type="submit">Save Task</button><a class="btn btn-outline-secondary rounded-pill px-4" href="${pageContext.request.contextPath}/tasks">Cancel</a></div>
    </form>
  </div>
</main></div></div>
<%@ include file="includes/footer.jsp" %>
