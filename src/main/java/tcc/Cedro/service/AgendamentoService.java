package tcc.Cedro.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tcc.Cedro.dto.request.AgendamentoRequest;
import tcc.Cedro.entity.Agendamento;
import tcc.Cedro.entity.Usuario;
import tcc.Cedro.entity.enums.StatusAgendamento;
import tcc.Cedro.exception.BusinessException;
import tcc.Cedro.repository.AgendamentoRepository;
import tcc.Cedro.repository.UsuarioRepository;
import java.util.List;

@Service
public class AgendamentoService {

    @Autowired
    private AgendamentoRepository repository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    public Agendamento criarAgendamento(AgendamentoRequest request, String emailPaciente) {
        boolean existeConflito = repository.existsByPsicologoIdAndDataHoraBetween(
                request.getPsicologoId(),
                request.getDataHora().minusMinutes(59),
                request.getDataHora().plusMinutes(59)
        );

        if (existeConflito) {
            throw new BusinessException("O profissional já possui uma consulta neste horário");
        }

        Usuario paciente = usuarioRepository.findByEmail(emailPaciente)
                .orElseThrow(() -> new BusinessException("Paciente não encontrado"));

        Usuario psicologo = usuarioRepository.findById(request.getPsicologoId())
                .orElseThrow(() -> new BusinessException("Psicólogo não encontrado"));

        if (!psicologo.isAprovado()) {
            throw new BusinessException("Profissional ainda não foi aprovado");
        }

        Agendamento agendamento = new Agendamento();
        agendamento.setPaciente(paciente);
        agendamento.setPsicologo(psicologo);
        agendamento.setDataHora(request.getDataHora());
        agendamento.setStatus(StatusAgendamento.AGENDADO);

        return repository.save(agendamento);
    }

    public List<Agendamento> listarPorPaciente(Long pacienteId) {
        return repository.findByPacienteId(pacienteId);
    }

    public List<Agendamento> listarPorPsicologo(Long psicologoId) {
        return repository.findByPsicologoId(psicologoId);
    }

    public Agendamento atualizarStatus(Long id, StatusAgendamento novoStatus) {
        Agendamento agendamento = repository.findById(id)
                .orElseThrow(() -> new BusinessException("Agendamento não encontrado"));

        agendamento.setStatus(novoStatus);
        return repository.save(agendamento);
    }

    public void cancelarAgendamento(Long id) {
        Agendamento agendamento = repository.findById(id)
                .orElseThrow(() -> new BusinessException("Agendamento não encontrado"));

        agendamento.setStatus(StatusAgendamento.CANCELADO);
        repository.save(agendamento);
    }
}
