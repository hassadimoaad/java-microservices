package com.gestion.service.api.api;

import com.gestion.service.api.to.AdherentTo;
import com.gestion.service.api.to.ErrorMessage;
import com.gestion.service.api.to.MessageTo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;

@Path("/gestion")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@Tag(name = "Gestion", description = "Opérations de gestion")
public interface GestionRestService {

        @GET
        @Path("/message")
        @Operation(summary = "Récupérer un message", description = "Retourne un message avec un code et un contenu")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "200", description = "Message récupéré avec succès", content = @Content(schema = @Schema(implementation = MessageTo.class))),
                        @ApiResponse(responseCode = "500", description = "Erreur interne du serveur", content = @Content(schema = @Schema(implementation = ErrorMessage.class)))
        })
        MessageTo getMessage();

        @GET
        @Path("/message/check")
        @Operation(summary = "Récupérer un message", description = "Retourne un message avec un code et un contenu")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "200", description = "Message récupéré avec succès", content = @Content(schema = @Schema(implementation = MessageTo.class)))
        })
        MessageTo getMessageByCode(@QueryParam("code") Integer code);

        @GET
        @Path("/adherent/id/{id}")
        @Operation(summary = "Récupérer un adhérent par ID", description = "Retourne les informations d'un adhérent à partir de son identifiant")
        @ApiResponses(value = {
                        @ApiResponse(responseCode = "200", description = "Adhérent trouvé", content = @Content(schema = @Schema(implementation = AdherentTo.class))),
                        @ApiResponse(responseCode = "404", description = "Adhérent non trouvé")
        })
        AdherentTo getAdherentById(@PathParam("id") Long id);
}
