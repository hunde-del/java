<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<aside class="sidebar bg-white app-card p-3">
  <div class="d-flex align-items-center gap-3 mb-4">
    <div class="brand-badge"><i class="bi bi-person"></i></div>
    <div>
      <div class="fw-bold"><c:out value="${sessionScope.user.fullName}" /></div>
      <small class="text-muted"><c:out value="${sessionScope.user.email}" /></small>
    </div>
  </div>
  <nav class="nav flex-column">
    <a class="nav-link ${active == 'dashboard' ? 'active' : ''}" href="${pageContext.request.contextPath}/dashboard"><i class="bi bi-speedometer2 me-2"></i>Dashboard</a>
    <a class="nav-link ${active == 'tasks' ? 'active' : ''}" href="${pageContext.request.contextPath}/tasks"><i class="bi bi-list-check me-2"></i>All Tasks</a>
    <a class="nav-link" href="${pageContext.request.contextPath}/tasks?view=pending"><i class="bi bi-hourglass-split me-2"></i>Pending Tasks</a>
    <a class="nav-link" href="${pageContext.request.contextPath}/tasks?view=completed"><i class="bi bi-check-circle me-2"></i>Completed Tasks</a>
    <a class="nav-link ${active == 'add' ? 'active' : ''}" href="${pageContext.request.contextPath}/tasks/add"><i class="bi bi-plus-circle me-2"></i>Add Task</a>
    <a class="nav-link ${active == 'profile' ? 'active' : ''}" href="${pageContext.request.contextPath}/profile"><i class="bi bi-person-gear me-2"></i>Profile</a>
  </nav>
</aside>
