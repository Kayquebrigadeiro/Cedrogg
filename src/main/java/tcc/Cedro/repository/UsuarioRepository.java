package tcc.Cedro.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tcc.Cedro.entity.Usuario;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByEmail(String email);
}
