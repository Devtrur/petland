package com.petland.petland_api.cadastro.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.petland.petland_api.cadastro.model.entity.AnimalEntity;

public interface AnimalRepository extends JpaRepository<AnimalEntity, Integer> {

}
