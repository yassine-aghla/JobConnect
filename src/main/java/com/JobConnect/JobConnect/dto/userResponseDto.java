package com.JobConnect.JobConnect.dto;

import com.JobConnect.JobConnect.entity.Enums.Role;
import lombok.Data;

@Data
public class userResponseDto {
    private String name;
    private String email;
    private boolean isActive;
    private Role role;
}
