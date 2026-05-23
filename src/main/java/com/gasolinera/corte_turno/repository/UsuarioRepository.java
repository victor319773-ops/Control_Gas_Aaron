package com.gasolinera.corte_turno.repository;

import com.gasolinera.corte_turno.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    // Busca en MySQL: SELECT * FROM usuario WHERE username = ?
    Optional<Usuario> findByUsername(String username);
}