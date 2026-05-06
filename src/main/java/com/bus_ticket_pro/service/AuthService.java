package com.bus_ticket_pro.service;

import com.bus_ticket_pro.enums.Role;
import com.bus_ticket_pro.model.dto.LoginRequest;
import com.bus_ticket_pro.model.dto.RegisterRequest;
import com.bus_ticket_pro.model.entity.User;
import com.bus_ticket_pro.model.entity.UserProfile;
import com.bus_ticket_pro.repository.UserProfileRepository;
import com.bus_ticket_pro.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.mindrot.jbcrypt.BCrypt;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final UserProfileRepository profileRepo;

    public String register(RegisterRequest request) {

        // check trùng username
        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            throw new RuntimeException("Username already exists");
        }

        // mã hóa password
        String hashed = BCrypt.hashpw(request.getPassword(), BCrypt.gensalt());

        // tạo user
        User user = User.builder()
                .username(request.getUsername())
                .password(hashed)
                .role(Role.PASSENGER)
                .build();

        // lưu user
        User savedUser = userRepository.save(user);

        UserProfile profile = UserProfile.builder()
                .user(savedUser)
                .build();

        profileRepo.save(profile);

        return "Register success";
    }

    // LOGIN
    public User login(LoginRequest request) {

        // tìm user
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // check password
        if (!BCrypt.checkpw(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Wrong password");
        }

//        if (!user.isActive()) {
//            throw new RuntimeException("Tài khoản đã bị khóa");
//        }
//
//        if (user.isSuspended()) {
//            throw new RuntimeException("Tài khoản đang bị đình chỉ");
//        }
        return user;
    }
}