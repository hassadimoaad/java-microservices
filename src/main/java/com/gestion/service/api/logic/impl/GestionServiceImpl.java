package com.gestion.service.api.logic.impl;

import com.gestion.service.api.logic.api.GestionService;
import com.gestion.service.api.to.MessageTo;
import com.github.dozermapper.core.Mapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named
public class GestionServiceImpl implements GestionService {

    private static final Logger logger = LoggerFactory.getLogger(GestionServiceImpl.class);

    private final Mapper dozer;

    @Inject
    public GestionServiceImpl(Mapper dozer) {
        this.dozer = dozer;
    }

    @Override
    public MessageTo getMessage() {
        MessageTo message = new MessageTo();
        logger.info("Getting message");
        message.setMessage("Test KO");
        message.setCode(400);
        return message;
    }
}
