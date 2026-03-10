package com.gestion.service.api.to;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Objet représentant une erreur")
public class ErrorMessage {

    @Schema(description = "Code de l'erreur", example = "INTERNAL_ERROR")
    private String code;

    @Schema(description = "Description de l'erreur", example = "Une erreur est survenue")
    private String message;

    public String getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public ErrorMessage(){

    }

    public ErrorMessage(String code, String message) {
        super();
        this.code = code;
        this.message = message;
    }

    @Override
    public String toString() {
        return "ErrorMessage [code=" + code + ", message=" + message + "]";
    }
}
