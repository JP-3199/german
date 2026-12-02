package com.example.demo.Service;

import com.example.demo.Entity.Usuario;
import com.example.demo.Repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Buscar por email (devuelve Optional para el login)
    public Optional<Usuario> findByEmail(String email) {
        return usuarioRepository.findByEmailIgnoreCase(email);
    }

    // Crear un nuevo usuario (encriptando la contraseña)
    public Usuario save(Usuario usuario) {
        usuario.setPasword(passwordEncoder.encode(usuario.getPasword()));
        return usuarioRepository.save(usuario);
    }

    // Obtener un usuario por ID (devuelve Usuario directo o null, tal como espera el Controller)
    public Usuario findById(Integer id) {
        return usuarioRepository.findById(id).orElse(null);
    }

    // Listar todos los usuarios
    public List<Usuario> findAll() {
        return usuarioRepository.findAll();
    }

    // Buscar por nombre
    public List<Usuario> findByNombre(String nombre) {
        return usuarioRepository.findByNombreContainingIgnoreCase(nombre);
    }

    // Actualizar un usuario
    public Usuario update(Usuario usuario) {
        if (usuario.getId() != null && usuarioRepository.existsById(usuario.getId())) {
            // Si envían una contraseña nueva que no esté ya encriptada, la encriptamos
            if (usuario.getPasword() != null && !usuario.getPasword().startsWith("$2a$")) {
                usuario.setPasword(passwordEncoder.encode(usuario.getPasword()));
            }
            return usuarioRepository.save(usuario);
        }
        return null;
    }

    // Actualización parcial
    public Usuario patch(Integer id, Map<String, Object> updates) {
        Usuario usuario = usuarioRepository.findById(id).orElse(null);
        if (usuario != null) {
            updates.forEach((key, value) -> {
                switch (key) {
                    case "nombre":
                        usuario.setNombre((String) value);
                        break;
                    case "apellidos":
                        usuario.setApellidos((String) value);
                        break;
                    case "email":
                        usuario.setEmail((String) value);
                        break;
                    case "pasword":
                        usuario.setPasword(passwordEncoder.encode((String) value));
                        break;
                }
            });
            return usuarioRepository.save(usuario);
        }
        return null;
    }

    // Eliminar un usuario
    public void deleteById(Integer id) {
        usuarioRepository.deleteById(id);
    }
}