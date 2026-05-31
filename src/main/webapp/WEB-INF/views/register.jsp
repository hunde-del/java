<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<c:set var="pageTitle" value="Register" />
<%@ include file="includes/header.jsp" %>
<main class="auth-page p-3">
  <div class="auth-card p-4 p-md-5" style="max-width: 560px; width: 100%;">
    <div class="text-center mb-4">
      <span class="brand-badge mx-auto mb-3"><i class="bi bi-person-plus fs-4"></i></span>
      <h1 class="h3 fw-bold">Create your TaskFlow account</h1>
      <p class="text-muted">Start organizing work, study, and personal priorities.</p>
    </div>
    <c:if test="${not empty error}"><div class="alert alert-danger"><c:out value="${error}" /></div></c:if>
    <form method="post" action="${pageContext.request.contextPath}/register">
      <div class="row g-3">
        <div class="col-md-6"><label class="form-label fw-semibold">Full Name</label><input class="form-control" name="fullName" required></div>
        <div class="col-md-6"><label class="form-label fw-semibold">Username</label><input class="form-control" name="username" required></div>
        <div class="col-12"><label class="form-label fw-semibold">Email</label><input class="form-control" type="email" name="email" required></div>
        <div class="col-md-6"><label class="form-label fw-semibold">Password</label><input class="form-control" type="password" name="password" required><small class="text-muted">8+ chars with uppercase, lowercase, number, symbol.</small></div>
        <div class="col-md-6"><label class="form-label fw-semibold">Confirm Password</label><input class="form-control" type="password" name="confirmPassword" required></div>
      </div>
      <button class="btn btn-primary w-100 rounded-pill py-2 mt-4" type="submit">Register</button>
    </form>
    <p class="text-center text-muted mt-4 mb-0">Already registered? <a href="${pageContext.request.contextPath}/login">Login</a></p>
  </div>
</main>
<%@ include file="includes/footer.jsp" %>
