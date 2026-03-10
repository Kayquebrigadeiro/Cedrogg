package tcc.Cedro.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tcc.Cedro.dto.request.PerfilPsicologoRequest;
import tcc.Cedro.dto.response.PerfilPsicologoResponse;
import tcc.Cedro.entity.Especialidade;
import tcc.Cedro.entity.PerfilPsicologo;
import tcc.Cedro.entity.Usuario;
import tcc.Cedro.entity.enums.TipoUsuario;
import tcc.Cedro.exception.BusinessException;
import tcc.Cedro.repository.EspecialidadeRepository;
import tcc.Cedro.repository.PerfilPsicologoRepository;
import tcc.Cedro.repository.UsuarioRepository;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PerfilPsicologoService {

    @Autowired
    private PerfilPsicologoRepository repository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private EspecialidadeRepository especialidadeRepository;

    @Transactional
    public PerfilPsicologoResponse criarPerfil(Long usuarioId, PerfilPsicologoRequest request) {
        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new BusinessException("Usuário não encontrado"));

        if (usuario.getTipo() != TipoUsuario.PROFISSIONAL_SAUDE) {
            throw new BusinessException("Apenas profissionais de saúde podem criar perfil");
        }

        List<Especialidade> especialidades = especialidadeRepository.findAllById(request.getEspecialidadesIds());

        PerfilPsicologo perfil = new PerfilPsicologo();
        perfil.setUsuario(usuario);
        perfil.setRegistroProfissional(request.getRegistroProfissional());
        perfil.setBiografia(request.getBiografia());
        perfil.setPrecoConsulta(request.getPrecoConsulta());
        perfil.setEspecialidades(especialidades);

        repository.save(perfil);
        return toResponse(perfil);
    }

    public List<PerfilPsicologoResponse> listarTodos() {
        return repository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public PerfilPsicologoResponse buscarPorUsuarioId(Long usuarioId) {
        PerfilPsicologo perfil = repository.findByUsuarioId(usuarioId)
                .orElseThrow(() -> new BusinessException("Perfil não encontrado"));
        return toResponse(perfil);
    }

    private PerfilPsicologoResponse toResponse(PerfilPsicologo perfil) {
        PerfilPsicologoResponse response = new PerfilPsicologoResponse();
        response.setId(perfil.getId());
        response.setUsuarioId(perfil.getUsuario().getId());
        response.setNomePsicologo(perfil.getUsuario().getNome());
        response.setRegistroProfissional(perfil.getRegistroProfissional());
        response.setBiografia(perfil.getBiografia());
        response.setPrecoConsulta(perfil.getPrecoConsulta());
        response.setEspecialidades(
            perfil.getEspecialidades().stream()
                .map(Especialidade::getNome)
                .collect(Collectors.toList())
        );
        return response;
    }
}
