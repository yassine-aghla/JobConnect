package com.JobConnect.JobConnect.repository;

import com.JobConnect.JobConnect.entity.Enums.ContractType;
import com.JobConnect.JobConnect.entity.Enums.OffreStatut;
import com.JobConnect.JobConnect.entity.JobOffer;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface JobOfferRepository extends JpaRepository<JobOffer , Long> {

    @Query("SELECT j FROM JobOffer j where j.contractType like %:contractType%")
     List<JobOffer> filtreBycontractType(@Param("contractType")ContractType contractType);

    @Query("SELECT j from JobOffer j where j.Location like %:location% ")
    List<JobOffer> filtreByLocation(@Param("location") String location);

    @Modifying
    @Transactional
    @Query("UPDATE JobOffer j SET j.statut=:newStatut where j.id=:id")
    int changeStatut(@Param("id") Long id,@Param("newStatut")OffreStatut newStatut);
}

