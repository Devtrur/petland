package com.petland.petland_api.cadastro.model;

import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;

@Data
@Embeddable
public class Perfil {
    @Enumerated(EnumType.STRING)
    private TipoPerfil tipo;
}