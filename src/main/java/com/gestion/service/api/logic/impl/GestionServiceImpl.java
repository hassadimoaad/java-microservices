package com.gestion.service.api.logic.impl;

import com.gestion.service.api.dataaccess.dao.AdherentDao;
import com.gestion.service.api.dataaccess.entities.Adherent;
import com.gestion.service.api.logic.api.GestionService;
import com.gestion.service.api.to.AdherentTo;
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
    @Inject
    private AdherentDao adherentDao;

    @Override
    public MessageTo getMessage() {
        MessageTo message = new MessageTo();
        logger.info("Getting message");
        message.setMessage("Test KO");
        message.setCode(400);
        return message;
    }

    @Override
    public MessageTo getMessageByCode(Integer code) {
        MessageTo message = new MessageTo();
        message.setCode(code);
        if (Integer.valueOf(200).equals(code)) {
            message.setMessage("Succeed");
        } else if (Integer.valueOf(404).equals(code)) {
            message.setMessage("Failed");
        } else {
            message.setMessage("Invalid Code");
        }
        return message;
    }

    @Override
    public AdherentTo getAdherentById(Long id) {
        Adherent adherent = adherentDao.findById(id);
        if (adherent == null) {
            return null;
        }
        return dozer.map(adherent, AdherentTo.class);
    }
}
