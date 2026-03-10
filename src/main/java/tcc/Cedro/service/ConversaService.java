package tcc.Cedro.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tcc.Cedro.entity.Conversa;
import tcc.Cedro.entity.Usuario;
import tcc.Cedro.exception.BusinessException;
import tcc.Cedro.repository.ConversaRepository;
import tcc.Cedro.repository.UsuarioRepository;
import java.util.List;

@Service
public class ConversaService {

    @Autowired
    private ConversaRepository repository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    public Conversa criarConversa(Long pacienteId, Long psicologoId) {
        Usuario paciente = usuarioRepository.findById(pacienteId)
                .orElseThrow(() -> new BusinessException("Paciente não encontrado"));
        
        Usuario psicologo = usuarioRepository.findById(psicologoId)
                .orElseThrow(() -> new BusinessException("Psicólogo não encontrado"));

        Conversa conversa = new Conversa();
        conversa.setPaciente(paciente);
        conversa.setPsicologo(psicologo);

        return repository.save(conversa);
    }

    public List<Conversa> listarConversas(Long usuarioId) {
        return repository.findByPacienteIdOrPsicologoId(usuarioId, usuarioId);
    }
}
