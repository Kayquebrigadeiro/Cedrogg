package tcc.Cedro.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import tcc.Cedro.entity.Conversa;
import tcc.Cedro.entity.Usuario;
import tcc.Cedro.repository.UsuarioRepository;
import tcc.Cedro.service.ConversaService;
import java.util.List;

@RestController
@RequestMapping("/conversas")
public class ConversaController {

    @Autowired
    private ConversaService service;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @PostMapping
    public ResponseEntity<Conversa> criar(
            @RequestParam Long pacienteId,
            @RequestParam Long psicologoId
    ) {
        return ResponseEntity.ok(service.criarConversa(pacienteId, psicologoId));
    }

    @GetMapping("/minhas")
    public ResponseEntity<List<Conversa>> listarMinhas(Authentication authentication) {
        Usuario usuario = usuarioRepository.findByEmail(authentication.getName()).orElseThrow();
        return ResponseEntity.ok(service.listarConversas(usuario.getId()));
    }
}
