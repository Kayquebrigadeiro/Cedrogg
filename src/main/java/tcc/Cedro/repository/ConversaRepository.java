package tcc.Cedro.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tcc.Cedro.entity.Conversa;
import java.util.List;

public interface ConversaRepository extends JpaRepository<Conversa, Long> {
    List<Conversa> findByPacienteIdOrPsicologoId(Long pacienteId, Long psicologoId);
}
