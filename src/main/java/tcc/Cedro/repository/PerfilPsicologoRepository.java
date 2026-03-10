package tcc.Cedro.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tcc.Cedro.entity.PerfilPsicologo;
import java.util.Optional;

public interface PerfilPsicologoRepository extends JpaRepository<PerfilPsicologo, Long> {
    Optional<PerfilPsicologo> findByUsuarioId(Long usuarioId);
}
