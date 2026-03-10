package tcc.Cedro.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tcc.Cedro.dto.request.PerfilPsicologoRequest;
import tcc.Cedro.dto.response.PerfilPsicologoResponse;
import tcc.Cedro.service.PerfilPsicologoService;
import java.util.List;

@RestController
@RequestMapping("/perfis-psicologo")
public class PerfilPsicologoController {

    @Autowired
    private PerfilPsicologoService service;

    @PostMapping("/usuario/{usuarioId}")
    public ResponseEntity<PerfilPsicologoResponse> criar(
            @PathVariable Long usuarioId,
            @Valid @RequestBody PerfilPsicologoRequest request
    ) {
        return ResponseEntity.ok(service.criarPerfil(usuarioId, request));
    }

    @GetMapping
    public ResponseEntity<List<PerfilPsicologoResponse>> listarTodos() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<PerfilPsicologoResponse> buscarPorUsuario(@PathVariable Long usuarioId) {
        return ResponseEntity.ok(service.buscarPorUsuarioId(usuarioId));
    }
}
