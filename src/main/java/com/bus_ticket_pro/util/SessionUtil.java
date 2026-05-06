package com.bus_ticket_pro.util;

import com.bus_ticket_pro.model.entity.User;
import jakarta.servlet.http.HttpSession;

public class SessionUtil {

    public static User getCurrentUser(HttpSession session) {
        return (User) session.getAttribute("user");
    }
}