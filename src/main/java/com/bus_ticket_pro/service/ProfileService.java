package com.bus_ticket_pro.service;

import com.bus_ticket_pro.model.dto.ProfileDTO;
import com.bus_ticket_pro.model.entity.User;
import com.bus_ticket_pro.model.entity.UserProfile;
import com.bus_ticket_pro.repository.UserProfileRepository;
import com.bus_ticket_pro.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProfileService {

    private final UserProfileRepository profileRepo;
    private final UserRepository userRepo;

    public ProfileDTO getProfile(Long userId) {

        UserProfile profile = profileRepo.findByUserId(userId)
                .orElse(new UserProfile());

        ProfileDTO dto = new ProfileDTO();

        dto.setFullName(profile.getFullName());
        dto.setPhone(profile.getPhone());
        dto.setEmail(profile.getEmail());
        dto.setAddress(profile.getAddress());

        return dto;
    }

    public void updateProfile(Long userId, ProfileDTO dto) {

        User user = userRepo.findById(userId).orElseThrow();

        UserProfile profile = profileRepo.findByUserId(userId)
                .orElse(new UserProfile());

        profile.setUser(user);
        profile.setFullName(dto.getFullName());
        profile.setPhone(dto.getPhone());
        profile.setEmail(dto.getEmail());
        profile.setAddress(dto.getAddress());

        profileRepo.save(profile);
    }
}