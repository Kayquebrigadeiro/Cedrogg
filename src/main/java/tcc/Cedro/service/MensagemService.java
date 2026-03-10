package tcc.Cedro.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tcc.Cedro.dto.request.MensagemRequest;
import tcc.Cedro.entity.Conversa;
import tcc.Cedro.entity.Mensagem;
import tcc.Cedro.entity.Usuario;
import tcc.Cedro.exception.BusinessException;
import tcc.Cedro.repository.ConversaRepository;
import tcc.Cedro.repository.MensagemRepository;
import tcc.Cedro.repository.UsuarioRepository;
import java.util.List;

@Service
public class MensagemService {

    @Autowired
    private MensagemRepository mensagemRepository;

    @Autowired
    private ConversaRepository conversaRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Transactional
    public void enviarMensagem(Long conversaId, MensagemRequest request, String emailRemetente) {
        Usuario remetente = usuarioRepository.findByEmail(emailRemetente)
                .orElseThrow(() -> new BusinessException("Usuário não encontrado"));

        Conversa conversa = conversaRepository.findById(conversaId)
                .orElseThrow(() -> new BusinessException("Conversa não encontrada"));

        if (!conversa.getPaciente().getId().equals(remetente.getId()) && 
            !conversa.getPsicologo().getId().equals(remetente.getId())) {
            throw new BusinessException("Acesso negado: Não pertence a esta conversa");
        }

        Mensagem mensagem = new Mensagem();
        mensagem.setConversa(conversa);
        mensagem.setRemetente(remetente);
        mensagem.setConteudo(request.getConteudo());

        mensagemRepository.save(mensagem);
    }

    @Transactional(readOnly = true)
    public List<Mensagem> listarMensagens(Long conversaId, String emailUsuario) {
        Conversa conversa = conversaRepository.findById(conversaId)
                .orElseThrow(() -> new BusinessException("Conversa não encontrada"));
        
        Usuario usuario = usuarioRepository.findByEmail(emailUsuario)
                .orElseThrow(() -> new BusinessException("Usuário não encontrado"));

        if (!conversa.getPaciente().getId().equals(usuario.getId()) && 
            !conversa.getPsicologo().getId().equals(usuario.getId())) {
            throw new BusinessException("Acesso negado: Não tem permissão para visualizar este chat");
        }

        return mensagemRepository.findByConversaIdOrderByDataEnvioAsc(conversaId);
    }
}
