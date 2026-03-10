package tcc.Cedro.dto.request;

import jakarta.validation.constraints.NotBlank;

public class MensagemRequest {
    
    @NotBlank(message = "A mensagem não pode estar vazia")
    private String conteudo;

    public String getConteudo() {
        return conteudo;
    }

    public void setConteudo(String conteudo) {
        this.conteudo = conteudo;
    }
}
