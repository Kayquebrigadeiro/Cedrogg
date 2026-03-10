package tcc.Cedro.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import tcc.Cedro.dto.response.UsuarioResponse;
import tcc.Cedro.entity.Usuario;
import tcc.Cedro.entity.enums.TipoUsuario;
import tcc.Cedro.exception.BusinessException;
import tcc.Cedro.repository.UsuarioRepository;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository repository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public List<UsuarioResponse> listarTodos() {
        return repository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public UsuarioResponse buscarPorId(Long id) {
        Usuario usuario = repository.findById(id)
                .orElseThrow(() -> new BusinessException("Usuário não encontrado"));
        return toResponse(usuario);
    }

    public UsuarioResponse atualizar(Long id, Usuario usuarioAtualizado) {
        Usuario usuario = repository.findById(id)
                .orElseThrow(() -> new BusinessException("Usuário não encontrado"));

        usuario.setNome(usuarioAtualizado.getNome());
        if (usuarioAtualizado.getSenha() != null && !usuarioAtualizado.getSenha().isEmpty()) {
            usuario.setSenha(passwordEncoder.encode(usuarioAtualizado.getSenha()));
        }

        repository.save(usuario);
        return toResponse(usuario);
    }

    public void deletar(Long id) {
        if (!repository.existsById(id)) {
            throw new BusinessException("Usuário não encontrado");
        }
        repository.deleteById(id);
    }

    public List<UsuarioResponse> listarProfissionais() {
        return repository.findAll().stream()
                .filter(u -> u.getTipo() == TipoUsuario.PROFISSIONAL_SAUDE && u.isAprovado())
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public UsuarioResponse aprovarProfissional(Long id) {
        Usuario usuario = repository.findById(id)
                .orElseThrow(() -> new BusinessException("Usuário não encontrado"));

        if (usuario.getTipo() != TipoUsuario.PROFISSIONAL_SAUDE) {
            throw new BusinessException("Usuário não é um profissional de saúde");
        }

        usuario.setAprovado(true);
        repository.save(usuario);
        return toResponse(usuario);
    }

    private UsuarioResponse toResponse(Usuario usuario) {
        UsuarioResponse response = new UsuarioResponse();
        response.setId(usuario.getId());
        response.setNome(usuario.getNome());
        response.setEmail(usuario.getEmail());
        response.setTipo(usuario.getTipo());
        response.setAprovado(usuario.isAprovado());
        return response;
    }
}
