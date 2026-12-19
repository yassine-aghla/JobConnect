package com.JobConnect.JobConnect.controller;

import com.JobConnect.JobConnect.dto.JobOfferDto;
import com.JobConnect.JobConnect.entity.Enums.ContractType;
import com.JobConnect.JobConnect.entity.Enums.OffreStatut;
import com.JobConnect.JobConnect.service.JobOffreService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.file.LinkOption;
import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/job-offres")
public class JobOffreController {
    private final JobOffreService jobOffreService;

    @PostMapping
    public ResponseEntity<JobOfferDto> save(@RequestBody JobOfferDto jobOfferDto)
    {
        JobOfferDto joboffreCreated=jobOffreService.create(jobOfferDto);

        return ResponseEntity.status(HttpStatus.CREATED).body(joboffreCreated);
    }

    @GetMapping
    public ResponseEntity<List<JobOfferDto>> getAllJobOffres(){
        List<JobOfferDto> offres = jobOffreService.getAllJobOffres();

        return ResponseEntity.ok(offres);
    }

    @GetMapping("/filtre/type")
    public ResponseEntity <List<JobOfferDto>> filtreByContractType(@RequestParam ContractType type)
    {
        List<JobOfferDto> jobfiltres = jobOffreService.filtreByTypeContract(type);
        return ResponseEntity.ok(jobfiltres);
    }

    @GetMapping("/{id}")
    public ResponseEntity<JobOfferDto> findById(@PathVariable Long id){
         JobOfferDto jobOfferDto=jobOffreService.show(id);
         return ResponseEntity.status(200).body(jobOfferDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> destroy(@PathVariable Long id)
    {
        jobOffreService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<JobOfferDto> update(@PathVariable Long id , @RequestBody JobOfferDto dto)
    {
        JobOfferDto updatedOffre =jobOffreService.Update(id,dto);
        return ResponseEntity.ok().body(updatedOffre);
    }

    @GetMapping("/filtre/location")
    public ResponseEntity <List<JobOfferDto>> filtreByLocation(@RequestParam String Location)
    {
        List<JobOfferDto> locationFiltres =jobOffreService.filtreByLocation(Location);
        return ResponseEntity.ok(locationFiltres);
    }

    @PatchMapping("/changeStatut/{id}")

    public ResponseEntity<Map<String,String>> changeStatut(@PathVariable Long id , @RequestParam OffreStatut statut)
    {
        jobOffreService.changeStatut(id, statut);

        Map<String, String> reponseSucces = Map.of(
            "status", "success",
            "message", "Le statut a été changé avec succès !"
        );
        return ResponseEntity.ok(reponseSucces);
    }


}
