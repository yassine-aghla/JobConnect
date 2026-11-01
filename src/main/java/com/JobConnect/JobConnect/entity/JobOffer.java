package com.JobConnect.JobConnect.entity;



import com.JobConnect.JobConnect.entity.Enums.*;
import jakarta.persistence.*;
import lombok.Data;


import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


@Entity
@Table(name = "job_offres")
@Data
public class JobOffer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false , length = 255)
    private String title;

    @Column(nullable = false , columnDefinition = "TEXT")
    private String description;

    private String Location;

    private Double SalaryMax;

    private Double SalaryMin;

    @Enumerated(EnumType.STRING)
    private ContractType contractType;

    @Enumerated(EnumType.STRING)
    private ExperienceLevel experienceLevel;

    @Enumerated(EnumType.STRING)
    private OffreStatut statut;

    private LocalDateTime created_at;

    private LocalDateTime updated_at;

    @PrePersist
    protected void onCreate(){
        this.statut=OffreStatut.ACTIVE;
        this.created_at=LocalDateTime.now();

    }

    @PreUpdate
    protected void onUpdate(){
        this.updated_at=LocalDateTime.now();
    }


    public String getDateDePublication() {
        LocalDateTime date = (this.updated_at == null) ? this.created_at : this.updated_at;

        return date.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
    }


}
