package com.JobConnect.JobConnect.mapper;

import com.JobConnect.JobConnect.dto.JobOfferDto;
import com.JobConnect.JobConnect.entity.JobOffer;
import org.springframework.stereotype.Component;

@Component
public class JobOfferMapper {

    public JobOffer toEntity(JobOfferDto jobOfferDto){
        JobOffer jobOffer = new JobOffer();

        jobOffer.setTitle(jobOfferDto.getTitle());
        jobOffer.setDescription(jobOfferDto.getDescription());
        jobOffer.setContractType(jobOfferDto.getContractType());
        jobOffer.setSalaryMax(jobOfferDto.getSalaryMax());
        jobOffer.setSalaryMin(jobOfferDto.getSalaryMin());
        jobOffer.setLocation(jobOfferDto.getLocation());
        jobOffer.setExperienceLevel(jobOfferDto.getExperienceLevel());
        jobOffer.setStatut(jobOfferDto.getStatut());
        return jobOffer;
    }

    public JobOfferDto toDto(JobOffer jobOffer) {
        JobOfferDto jobOfferDto = new JobOfferDto();

        jobOfferDto.setTitle(jobOffer.getTitle());
        jobOfferDto.setDescription(jobOffer.getDescription());
        jobOfferDto.setContractType(jobOffer.getContractType());
        jobOfferDto.setSalaryMax(jobOffer.getSalaryMax());
        jobOfferDto.setSalaryMin(jobOffer.getSalaryMin());
        jobOfferDto.setLocation(jobOffer.getLocation());
        jobOfferDto.setExperienceLevel(jobOffer.getExperienceLevel());
        jobOfferDto.setStatut(jobOffer.getStatut());
        jobOfferDto.setDateDePublication(jobOffer.getDateDePublication());

        return jobOfferDto;
    }

}
