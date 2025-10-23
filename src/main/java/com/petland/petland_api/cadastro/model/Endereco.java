package com.petland.petland_api.cadastro.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Data;

@Data
@Embeddable
public class Endereco {

    @Column(name = "Logradouro", length = 50)
    private String logradouro;
    @Column(name = "Numero", length = 6)
    private String numero;
}
