package com.petland.petland_api.cadastro.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.petland.petland_api.cadastro.model.ProdutoServico;

public interface ProdutoServicoRepository extends JpaRepository<ProdutoServico, Integer> {

}
