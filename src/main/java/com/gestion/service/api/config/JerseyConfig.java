package com.gestion.service.api.config;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.jakarta.rs.json.JacksonJsonProvider;
import com.gestion.service.api.service.rest.exception.ServiceExceptionHandler;
import com.gestion.service.api.service.rest.impl.GestionServiceRestServiceImpl;
import io.swagger.v3.jaxrs2.integration.resources.OpenApiResource;
import io.swagger.v3.oas.integration.SwaggerConfiguration;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.context.annotation.Configuration;

import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.ext.ContextResolver;
import jakarta.ws.rs.ext.Provider;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Set;
import java.util.TimeZone;

@Configuration
@ApplicationPath("/service/")
public class JerseyConfig extends ResourceConfig {

    public JerseyConfig(ObjectMapper objectMapper) {
        register(ServiceExceptionHandler.class);
        register(new ObjectMapperContextResolver(objectMapper));
        register(new JacksonJsonProvider(objectMapper));
        register(GestionServiceRestServiceImpl.class);

        configureSwagger();
    }

    private void configureSwagger() {
        OpenAPI openAPI = new OpenAPI()
                .info(new Info()
                        .title("Gestion Service API")
                        .version("1.0.0")
                        .description("API REST du service de gestion")
                        .contact(new Contact()
                                .name("Equipe Gestion")
                                .email("gestion@example.com")))
                .servers(List.of(
                        new Server()
                                .url("/service")
                                .description("Serveur local")));

        SwaggerConfiguration swaggerConfig = new SwaggerConfiguration()
                .openAPI(openAPI)
                .resourcePackages(Set.of(
                        "com.gestion.service.api.api",
                        "com.gestion.service.api.service.rest.impl"))
                .prettyPrint(true);

        OpenApiResource openApiResource = new OpenApiResource();
        openApiResource.openApiConfiguration(swaggerConfig);
        register(openApiResource);
    }

    @Provider
    public static class ObjectMapperContextResolver implements ContextResolver<ObjectMapper> {
        private final ObjectMapper mapper;

        public ObjectMapperContextResolver(ObjectMapper mapper) {
            mapper.setTimeZone(TimeZone.getDefault());
            mapper.setDateFormat(new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss"));
            mapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);
            mapper.configure(SerializationFeature.ORDER_MAP_ENTRIES_BY_KEYS, true);
            this.mapper = mapper;
        }

        @Override
        public ObjectMapper getContext(Class<?> type) {
            return mapper;
        }
    }


}
