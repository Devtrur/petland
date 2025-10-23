package com.petland.petland_api.atendimento.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.petland.petland_api.atendimento.model.entity.AtendimentoEntity;

public interface AtendimentoRepository extends JpaRepository<AtendimentoEntity, Integer> {

}
