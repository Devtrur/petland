package com.petland.petland_api.atendimento.model.service;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.petland.petland_api.atendimento.model.dto.AtendimentoRequest;
import com.petland.petland_api.atendimento.model.entity.AtendimentoEntity;
import com.petland.petland_api.atendimento.repository.AtendimentoRepository;

@Service
public class AtendimentoService {
    @Autowired
    private AtendimentoRepository atendimentoRepository;

    public Integer gravar(AtendimentoRequest requisicao) {
        AtendimentoEntity entity = new AtendimentoEntity();
        BeanUtils.copyProperties(requisicao, entity);
        return atendimentoRepository.save(entity).getId();
    }
}
