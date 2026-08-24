package com.senai.cantina.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * DTO de saída com todas as informações de um lanche.
 * Usado na consulta por ID, no cadastro e na atualização.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LancheResponseDTO {

    private Long id;
    private String nome;
    private String descricao;
    private BigDecimal preco;
    private String categoria;
    private Boolean disponivel;

}
