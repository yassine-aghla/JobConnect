package com.JobConnect.JobConnect.service;


import com.JobConnect.JobConnect.dto.JobOfferDto;
import com.JobConnect.JobConnect.entity.Enums.ContractType;
import com.JobConnect.JobConnect.entity.Enums.OffreStatut;
import com.JobConnect.JobConnect.entity.JobOffer;
import com.JobConnect.JobConnect.mapper.JobOfferMapper;
import com.JobConnect.JobConnect.repository.JobOfferRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;

@RequiredArgsConstructor
@Service
public class JobOffreService {

    private final JobOfferRepository jobOfferRepository;
    private final JobOfferMapper jobOfferMapper;

    public List<JobOfferDto> getAllJobOffres()
    {
       List<JobOffer> jobOffers=jobOfferRepository.findAll();

       return jobOffers.stream().map(jobOfferMapper::toDto).toList();
    }

    public JobOfferDto create(JobOfferDto jobOfferDto)
    {
        JobOffer jobOffer=jobOfferMapper.toEntity(jobOfferDto);
        JobOffer jobOffreCreated=jobOfferRepository.save(jobOffer);

        return jobOfferMapper.toDto(jobOffreCreated);
    }

    public JobOfferDto show(Long id)
    {
        JobOffer jobOffer =jobOfferRepository.getById(id);
        return jobOfferMapper.toDto(jobOffer);
    }

    public void delete(Long id)
    {
        JobOffer jobOffer =jobOfferRepository.getById(id);
        jobOfferRepository.delete(jobOffer);
    }

    public JobOfferDto Update(Long id , JobOfferDto dto)
    {


        JobOffer existingJobOffre = jobOfferRepository.getById(id);

        existingJobOffre.setTitle(dto.getTitle());
        existingJobOffre.setDescription(dto.getDescription());
        existingJobOffre.setLocation(dto.getLocation());
        existingJobOffre.setSalaryMin(dto.getSalaryMin());
        existingJobOffre.setSalaryMax(dto.getSalaryMax());
        existingJobOffre.setContractType(dto.getContractType());
        existingJobOffre.setExperienceLevel(dto.getExperienceLevel());

        JobOffer jobOfferUpdated = jobOfferRepository.save(existingJobOffre);

        return jobOfferMapper.toDto(jobOfferUpdated);

    }

    public List<JobOfferDto> filtreByTypeContract(ContractType type)
    {
        List<JobOffer> jobOfferListFiltres = jobOfferRepository.filtreBycontractType(type);
        return jobOfferListFiltres.stream().map(jobOfferMapper::toDto).toList();
    }

    public List<JobOfferDto> filtreByLocation(String Location)
    {

        List<JobOffer> jobOfferslocations=jobOfferRepository.filtreByLocation(Location);
        return jobOfferslocations.stream().map(jobOfferMapper::toDto).toList();
    }

    public int changeStatut(Long id , OffreStatut newStatut)
    {
        JobOffer offer=jobOfferRepository.findById(id).orElseThrow(()->new RuntimeException("offre introuvable"));
        return  jobOfferRepository.changeStatut(id,newStatut);
    }
}
