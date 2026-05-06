package com.bus_ticket_pro.service;

import com.bus_ticket_pro.enums.Role;
import com.bus_ticket_pro.model.entity.User;
import com.bus_ticket_pro.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepo;

    public List<User> getAll() {
        return userRepo.findAll();
    }

    public void delete(Long id) {
        userRepo.deleteById(id);
    }

    public void toggleRole(Long id) {

        User user = userRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getRole() == Role.ADMIN) {
            user.setRole(Role.PASSENGER);
        } else {
            user.setRole(Role.ADMIN);
        }

        userRepo.save(user);
    }

    public void changeRole(Long id) {

        User user = userRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getRole() == Role.ADMIN) {
            throw new RuntimeException("Không thể đổi role ADMIN");
        }

        if (user.getRole() == Role.PASSENGER) {
            user.setRole(Role.STAFF);
        } else if (user.getRole() == Role.STAFF) {
            user.setRole(Role.PASSENGER);
        }

        userRepo.save(user);
    }

    // Đình chỉ tài khoản
    public void toggleSuspend(Long id) {

        User user = userRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getRole() == Role.ADMIN) {
            throw new RuntimeException("Không thể đình chỉ ADMIN");
        }

        user.setSuspended(!user.isSuspended());

        userRepo.save(user);
    }

    // Khóa tài khoản
    public void toggleActive(Long id) {

        User user = userRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getRole() == Role.ADMIN) {
            throw new RuntimeException("Không thể khóa ADMIN");
        }

        user.setActive(!user.isActive());

        userRepo.save(user);
    }
}