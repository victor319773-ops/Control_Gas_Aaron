package com.gasolinera.corte_turno.repository;

import com.gasolinera.corte_turno.model.Corte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CorteRepository extends JpaRepository<Corte, Long> {
    // No necesitas escribir nada más aquí, Spring se encarga de todo.
}