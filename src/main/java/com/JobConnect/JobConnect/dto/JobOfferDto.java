package com.JobConnect.JobConnect.dto;

import com.JobConnect.JobConnect.entity.Enums.ContractType;
import com.JobConnect.JobConnect.entity.Enums.ExperienceLevel;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class JobOfferDto {

    private String title;
    private String description;
    private String Location;
    private Double SalaryMax;
    private Double SalaryMin;
    private ContractType contractType;
    private ExperienceLevel experienceLevel;
    private String dateDePublication;
}
