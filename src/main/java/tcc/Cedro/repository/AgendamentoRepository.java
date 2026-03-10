package tcc.Cedro.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tcc.Cedro.entity.Agendamento;
import java.time.LocalDateTime;
import java.util.List;

public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {
    
    @Query("SELECT CASE WHEN COUNT(a) > 0 THEN true ELSE false END FROM Agendamento a " +
           "WHERE a.psicologo.id = :psicologoId " +
           "AND a.dataHora BETWEEN :inicio AND :fim " +
           "AND a.status != 'CANCELADO'")
    boolean existsByPsicologoIdAndDataHoraBetween(
        @Param("psicologoId") Long psicologoId,
        @Param("inicio") LocalDateTime inicio,
        @Param("fim") LocalDateTime fim
    );
    
    List<Agendamento> findByPacienteId(Long pacienteId);
    List<Agendamento> findByPsicologoId(Long psicologoId);
}
