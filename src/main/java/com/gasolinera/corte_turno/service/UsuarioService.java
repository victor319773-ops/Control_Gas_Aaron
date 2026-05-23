package com.gasolinera.corte_turno.service;

import com.gasolinera.corte_turno.model.Usuario;
import com.gasolinera.corte_turno.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    /**
     * Valida si las credenciales coinciden con algún registro en la base de datos.
     */
    public Usuario autenticar(String username, String password) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findByUsername(username);
        
        // Si el usuario existe y la contraseña coincide exactamente, es válido
        if (usuarioOpt.isPresent() && usuarioOpt.get().getPassword().equals(password)) {
            return usuarioOpt.get();
        }
        return null; // Si algo falla, deniega el acceso
    }

    /**
     
     * Recibe el nuevo objeto Usuario creado desde el controlador y lo persiste en MySQL.
     */
    public void guardarUsuario(Usuario usuario) {
        usuarioRepository.save(usuario);
    }
}