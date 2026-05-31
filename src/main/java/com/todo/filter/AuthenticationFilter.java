package com.todo.filter;

import java.io.IOException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebFilter("/*")
public class AuthenticationFilter implements Filter {
    private static final Set<String> PUBLIC_PATHS = new HashSet<>(Arrays.asList("/login", "/register", "/assets"));

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;
        String path = req.getRequestURI().substring(req.getContextPath().length());
        boolean publicPath = PUBLIC_PATHS.stream().anyMatch(path::startsWith) || "/".equals(path);
        HttpSession session = req.getSession(false);
        boolean authenticated = session != null && session.getAttribute("user") != null;
        if (!authenticated && !publicPath) {
            res.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        if (authenticated && ("/login".equals(path) || "/register".equals(path) || "/".equals(path))) {
            res.sendRedirect(req.getContextPath() + "/dashboard");
            return;
        }
        chain.doFilter(request, response);
    }
}
