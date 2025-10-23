package com.petland.petland_api.cadastro.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.petland.petland_api.cadastro.model.dto.AnimalRequest;
import com.petland.petland_api.cadastro.model.dto.AnimalResponse;
import com.petland.petland_api.cadastro.model.entity.AnimalEntity;
import com.petland.petland_api.cadastro.repository.AnimalRepository;

@Service
public class AnimalService {

    @Autowired
    private AnimalRepository animalRepository;

    public Integer gravar(AnimalRequest requisicao) {
        AnimalEntity entity = new AnimalEntity();
        BeanUtils.copyProperties(requisicao, entity);
        return animalRepository.save(entity).getId();
    }

    public Integer alterar(Integer id, AnimalRequest requisicao) {
        AnimalEntity entity = animalRepository.findById(id).orElse(null);
        if (entity != null) {
            BeanUtils.copyProperties(requisicao, entity);
            return animalRepository.save(entity).getId();
        }
        return null;
    }

    public void deletar(Integer id) {
        animalRepository.deleteById(id);
    }

    public List<AnimalResponse> listar() {
        List<AnimalEntity> entities = animalRepository.findAll();
        List<AnimalResponse> response = new ArrayList<>();
        for (AnimalEntity e : entities) {
            AnimalResponse res = new AnimalResponse();
            BeanUtils.copyProperties(e, res);
            response.add(res);
        }
        return response;
    }
}
