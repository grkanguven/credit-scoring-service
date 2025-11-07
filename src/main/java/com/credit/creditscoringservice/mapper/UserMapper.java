package com.credit.creditscoringservice.mapper;

import com.credit.creditscoringservice.dto.UserDTO;
import com.credit.creditscoringservice.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserDTO toDTO(User user) {
        if (user == null) return null;

        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole());
        dto.setTenantId(user.getTenantId());
        dto.setCreditScore(user.getCreditScore());
        dto.setAiPredictedScore(user.getAiPredictedScore());
        return dto;
    }

    public User toEntity(UserDTO dto) {
        if (dto == null) return null;

        User user = new User();
        user.setId(dto.getId());
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setRole(dto.getRole() != null ? dto.getRole() : "ROLE_USER");
        user.setTenantId(dto.getTenantId() != null ? dto.getTenantId() : "default");
        user.setCreditScore(dto.getCreditScore());
        user.setAiPredictedScore(dto.getAiPredictedScore());
        user.setPassword("temp"); // şifre henüz service tarafında ayarlanacak
        return user;
    }
}
