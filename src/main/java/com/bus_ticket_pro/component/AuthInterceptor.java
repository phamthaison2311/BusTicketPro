package com.bus_ticket_pro.component;

import com.bus_ticket_pro.enums.Role;
import com.bus_ticket_pro.model.entity.User;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendError(401, "Unauthorized");
            return false;
        }

        User user = (User) session.getAttribute("user");

        String uri = request.getRequestURI();

        if (uri.startsWith("/admin") && user.getRole() != Role.ADMIN) {
            response.sendError(403, "Forbidden");
            return false;
        }

        if (uri.startsWith("/staff") && user.getRole() == Role.PASSENGER) {
            response.sendError(403, "Forbidden");
            return false;
        }

        return true;
    }
}