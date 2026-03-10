package tcc.Cedro.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.List;

public class PerfilPsicologoRequest {

    @NotBlank(message = "O registro profissional é obrigatório")
    private String registroProfissional;

    private String biografia;

    @NotNull(message = "O preço da consulta deve ser informado")
    private BigDecimal precoConsulta;

    @NotNull
    private List<Long> especialidadesIds;

    public String getRegistroProfissional() {
        return registroProfissional;
    }

    public void setRegistroProfissional(String registroProfissional) {
        this.registroProfissional = registroProfissional;
    }

    public String getBiografia() {
        return biografia;
    }

    public void setBiografia(String biografia) {
        this.biografia = biografia;
    }

    public BigDecimal getPrecoConsulta() {
        return precoConsulta;
    }

    public void setPrecoConsulta(BigDecimal precoConsulta) {
        this.precoConsulta = precoConsulta;
    }

    public List<Long> getEspecialidadesIds() {
        return especialidadesIds;
    }

    public void setEspecialidadesIds(List<Long> especialidadesIds) {
        this.especialidadesIds = especialidadesIds;
    }
}
