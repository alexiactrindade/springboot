package com.alexia.restaurante.repository;

import com.alexia.restaurante.model.Prato;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PratoRepository extends JpaRepository<Prato, Long> {

    // Busca pratos onde a categoria contém o texto pesquisado (LIKE %categoria%)
    List<Prato> findByCategoriaContaining(String categoria);

    // Busca pratos por categoria e disponibilidade, ordenando pelo nome
    List<Prato> findByCategoriaAndPratoDisponivelOrderByNomeAsc(String categoria, boolean pratoDisponivel);
}