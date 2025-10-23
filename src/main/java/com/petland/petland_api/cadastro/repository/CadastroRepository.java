package com.petland.petland_api.cadastro.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.petland.petland_api.cadastro.model.entity.CadastroEntity;

public interface CadastroRepository extends JpaRepository<CadastroEntity, Integer> {

}
