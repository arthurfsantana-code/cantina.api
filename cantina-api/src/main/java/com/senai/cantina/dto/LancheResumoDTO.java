package com.senai.cantina.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * DTO resumido utilizado na listagem geral do cardápio: contém apenas
 * nome e preço, conforme especificado na Situação de Aprendizagem.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LancheResumoDTO {

    private String nome;
    private BigDecimal preco;

}
