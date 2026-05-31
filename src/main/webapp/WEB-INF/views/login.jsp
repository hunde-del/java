<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<c:set var="pageTitle" value="Login" />
<%@ include file="includes/header.jsp" %>
<main class="auth-page p-3">
  <div class="auth-card p-4 p-md-5" style="max-width: 460px; width: 100%;">
    <div class="text-center mb-4">
      <span class="brand-badge mx-auto mb-3"><i class="bi bi-check2-square fs-4"></i></span>
      <h1 class="h3 fw-bold">Welcome back</h1>
      <p class="text-muted">Sign in to manage your productivity dashboard.</p>
    </div>
    <c:if test="${not empty error}"><div class="alert alert-danger"><c:out value="${error}" /></div></c:if>
    <c:if test="${not empty success}"><div class="alert alert-success"><c:out value="${success}" /></div></c:if>
    <form method="post" action="${pageContext.request.contextPath}/login" novalidate>
      <div class="mb-3">
        <label class="form-label fw-semibold">Username or Email</label>
        <input class="form-control" name="usernameOrEmail" required autofocus>
      </div>
      <div class="mb-3">
        <label class="form-label fw-semibold">Password</label>
        <input class="form-control" id="loginPassword" type="password" name="password" required>
      </div>
      <button class="btn btn-primary w-100 rounded-pill py-2" type="submit">Login</button>
    </form>
    <p class="text-center text-muted mt-4 mb-0">New here? <a href="${pageContext.request.contextPath}/register">Create an account</a></p>
  </div>
</main>
<%@ include file="includes/footer.jsp" %>
