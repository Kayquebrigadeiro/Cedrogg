package tcc.Cedro.dto.response;

import java.math.BigDecimal;
import java.util.List;

public class PerfilPsicologoResponse {
    
    private Long id;
    private Long usuarioId;
    private String nomePsicologo;
    private String registroProfissional;
    private String biografia;
    private BigDecimal precoConsulta;
    private List<String> especialidades;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(Long usuarioId) {
        this.usuarioId = usuarioId;
    }

    public String getNomePsicologo() {
        return nomePsicologo;
    }

    public void setNomePsicologo(String nomePsicologo) {
        this.nomePsicologo = nomePsicologo;
    }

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

    public List<String> getEspecialidades() {
        return especialidades;
    }

    public void setEspecialidades(List<String> especialidades) {
        this.especialidades = especialidades;
    }
}
