package com.petland.petland_api.cadastro.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.petland.petland_api.cadastro.model.dto.CadastroRequest;
import com.petland.petland_api.cadastro.model.dto.CadastroResponse;
import com.petland.petland_api.cadastro.model.entity.CadastroEntity;
import com.petland.petland_api.cadastro.repository.CadastroRepository;

@Service
public class CadastroService {
    @Autowired
    private CadastroRepository cadastroRepository;

    public Integer gravar(CadastroRequest requisicao) {
        CadastroEntity entity = new CadastroEntity();
        BeanUtils.copyProperties(requisicao, entity);
        return cadastroRepository.save(entity).getId();
    }

    public Integer alterar(Integer id, CadastroRequest requisicao) {
        CadastroEntity entity = cadastroRepository.findById(id).orElse(null);
        if (entity != null) {
            BeanUtils.copyProperties(requisicao, entity);
            return cadastroRepository.save(entity).getId();
        }
        return null;
    }

    public void deletar(Integer id) {
        cadastroRepository.deleteById(id);
    }

    public List<CadastroResponse> listar() {
        List<CadastroEntity> entities = cadastroRepository.findAll();
        List<CadastroResponse> response = new ArrayList<>();
        for (CadastroEntity e : entities) {
            CadastroResponse res = new CadastroResponse();
            BeanUtils.copyProperties(e, res);
            response.add(res);
        }
        return response;
    }

}