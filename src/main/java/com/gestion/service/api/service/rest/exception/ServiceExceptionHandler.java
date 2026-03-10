package com.gestion.service.api.service.rest.exception;

import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

import com.gestion.service.api.to.ErrorMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;

@Provider
public class ServiceExceptionHandler implements ExceptionMapper<Throwable> {

    private static final String ERR_LOG_FORMAT = "{} : {}";

    private static final Logger LOGGER = LoggerFactory.getLogger(ServiceExceptionHandler.class);

    @Override
    public Response toResponse(Throwable exception) {

        return switch (exception) {
            case BadRequestException badRequestException -> {
                String[] parts = badRequestException.getMessage().split(":");
                ErrorMessage em = new ErrorMessage();
                em.setCode(parts[0]);
                em.setMessage(parts[1]);

                LOGGER.error(ERR_LOG_FORMAT, em.getCode(), em.getMessage());
                yield Response.status(badRequestException.getResponse().getStatus()).entity(em).build();
            }
            case WebApplicationException webApplicationException -> {
                ErrorMessage em = new ErrorMessage();
                em.setCode(String.valueOf(webApplicationException.getResponse().getStatus()));
                em.setMessage(webApplicationException.getMessage());

                LOGGER.error(ERR_LOG_FORMAT, em.getCode(), em.getMessage());
                yield Response.status(webApplicationException.getResponse().getStatus()).entity(em).build();
            }
            case DataIntegrityViolationException dataIntExcp -> {
                ErrorMessage em = new ErrorMessage();
                em.setCode("SAVE_ERROR");
                Throwable rootCause = dataIntExcp.getRootCause();
                em.setMessage(rootCause != null ? rootCause.getMessage() : dataIntExcp.getMessage());

                LOGGER.error(ERR_LOG_FORMAT, em.getCode(), em.getMessage());
                yield Response.status(Response.Status.BAD_REQUEST.getStatusCode()).entity(em).build();
            }
            default -> {
                ErrorMessage em = new ErrorMessage();
                em.setCode(ErrorEnum.GLOBAL_500_ERROR_CODE.getErrorValue());
                em.setMessage(ErrorEnum.GLOBAL_500_ERROR_DESCRIPTION.getErrorValue() + " : We apologize for the inconvenience.");

                LOGGER.error("{} : {} : {}", em.getCode(), exception.getClass().getName(), exception.getMessage());
                LOGGER.error("Exception details", exception);
                yield Response.status(Response.Status.INTERNAL_SERVER_ERROR.getStatusCode()).entity(em).build();
            }
        };

    }
}
