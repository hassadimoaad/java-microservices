package com.gestion.service.api.to;

import lombok.Getter;
import lombok.Setter;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
public class AdherentTo implements Serializable {

    private Long id;
    private String firstName;
    private String lastName;
    private String address;
    private LocalDate dateNaissance;
    private String userId;
    private LocalDateTime dateCreation;
}
