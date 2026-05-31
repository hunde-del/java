<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="Access Denied" />
<%@ include file="includes/header.jsp" %>
<main class="auth-page p-3"><div class="auth-card text-center p-5"><h1 class="display-5 fw-bold">Access Denied</h1><p class="text-muted">You do not have permission to access this resource.</p><a class="btn btn-primary rounded-pill" href="${pageContext.request.contextPath}/dashboard">Back to Dashboard</a></div></main>
<%@ include file="includes/footer.jsp" %>
