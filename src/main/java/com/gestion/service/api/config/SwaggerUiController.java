package com.gestion.service.api.config;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class SwaggerUiController {

    @GetMapping({"/swagger-ui/index.html", "/swagger-ui"})
    public String redirectToSwaggerUi() {
        return "redirect:/swagger-ui.html";
    }
}
