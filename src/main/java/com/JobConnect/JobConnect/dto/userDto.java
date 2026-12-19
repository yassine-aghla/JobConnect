package com.JobConnect.JobConnect.dto;

import com.JobConnect.JobConnect.entity.Enums.Role;
import lombok.Data;

@Data
public class userDto {
    private String name;
    private String email;
    private String password;
    private boolean isActive;
    private Role role;

}
