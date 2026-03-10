package tcc.Cedro.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import tcc.Cedro.dto.request.LoginRequest;
import tcc.Cedro.dto.request.RegistroRequest;
import tcc.Cedro.dto.response.AuthResponse;
import tcc.Cedro.entity.Usuario;
import tcc.Cedro.entity.enums.TipoUsuario;
import tcc.Cedro.exception.BusinessException;
import tcc.Cedro.repository.UsuarioRepository;
import tcc.Cedro.security.JwtService;

@Service
public class AuthService {

    @Autowired
    private UsuarioRepository repository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private AuthenticationManager authenticationManager;

    public AuthResponse registrar(RegistroRequest request) {
        if (repository.findByEmail(request.getEmail()).isPresent()) {
            throw new BusinessException("Email já cadastrado");
        }

        Usuario usuario = new Usuario();
        usuario.setNome(request.getNome());
        usuario.setEmail(request.getEmail());
        usuario.setSenha(passwordEncoder.encode(request.getSenha()));
        usuario.setTipo(request.getTipo());

        if (request.getTipo() == TipoUsuario.PROFISSIONAL_SAUDE) {
            usuario.setAprovado(false);
        }

        repository.save(usuario);

        String jwtToken = jwtService.generateToken(usuario);
        return new AuthResponse(jwtToken);
    }

    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getSenha())
        );

        Usuario usuario = repository.findByEmail(request.getEmail())
                .orElseThrow(() -> new BusinessException("Usuário não encontrado"));

        String jwtToken = jwtService.generateToken(usuario);
        return new AuthResponse(jwtToken);
    }
}
