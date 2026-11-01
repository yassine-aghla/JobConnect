package com.JobConnect.JobConnect.dto;

import com.JobConnect.JobConnect.entity.Enums.ContractType;
import com.JobConnect.JobConnect.entity.Enums.ExperienceLevel;
import com.JobConnect.JobConnect.entity.Enums.OffreStatut;
import lombok.Data;


@Data
public class JobOfferDto {

    private String title;
    private String description;
    private String Location;
    private Double SalaryMax;
    private Double SalaryMin;
    private ContractType contractType;
    private ExperienceLevel experienceLevel;
    private OffreStatut statut;
    private String dateDePublication;
}
