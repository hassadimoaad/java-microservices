package com.gestion.service.api.to;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@Schema(description = "Objet de transfert représentant un message")
public class MessageTo implements Serializable {

    @Schema(description = "Code du message", example = "200")
    private Integer code;

    @Schema(description = "Contenu du message", example = "Opération réussie")
    private String message;
}
