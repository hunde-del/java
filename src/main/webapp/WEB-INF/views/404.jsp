<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="404" />
<%@ include file="includes/header.jsp" %>
<main class="auth-page p-3"><div class="auth-card text-center p-5"><h1 class="display-4 fw-bold">404</h1><p class="text-muted">The page you requested could not be found.</p><a class="btn btn-primary rounded-pill" href="${pageContext.request.contextPath}/dashboard">Back to Dashboard</a></div></main>
<%@ include file="includes/footer.jsp" %>
