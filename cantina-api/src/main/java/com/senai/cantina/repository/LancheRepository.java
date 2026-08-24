package com.senai.cantina.repository;

import com.senai.cantina.model.Lanche;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Camada de acesso a dados. Todo acesso ao banco de dados fica isolado
 * aqui, através do Spring Data JPA — nenhuma outra camada consulta o
 * banco diretamente.
 */
@Repository
public interface LancheRepository extends JpaRepository<Lanche, Long> {
}
