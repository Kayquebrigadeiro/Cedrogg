package tcc.Cedro.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import tcc.Cedro.dto.request.MensagemRequest;
import tcc.Cedro.entity.Mensagem;
import tcc.Cedro.service.MensagemService;
import java.util.List;

@RestController
@RequestMapping("/conversas/{conversaId}/mensagens")
public class MensagemController {

    @Autowired
    private MensagemService mensagemService;

    @PostMapping
    public ResponseEntity<Void> enviarMensagem(
            @PathVariable Long conversaId,
            @Valid @RequestBody MensagemRequest request,
            Authentication authentication
    ) {
        mensagemService.enviarMensagem(conversaId, request, authentication.getName());
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping
    public ResponseEntity<List<Mensagem>> listarMensagens(
            @PathVariable Long conversaId,
            Authentication authentication
    ) {
        return ResponseEntity.ok(mensagemService.listarMensagens(conversaId, authentication.getName()));
    }
}
