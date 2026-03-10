package tcc.Cedro.dto.request;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public class AgendamentoRequest {

    @NotNull(message = "ID do psicólogo é obrigatório")
    private Long psicologoId;

    @NotNull(message = "Data e hora são obrigatórias")
    @Future(message = "Data deve ser futura")
    private LocalDateTime dataHora;

    public Long getPsicologoId() {
        return psicologoId;
    }

    public void setPsicologoId(Long psicologoId) {
        this.psicologoId = psicologoId;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }
}
