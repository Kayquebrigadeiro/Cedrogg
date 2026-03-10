package tcc.Cedro.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tcc.Cedro.entity.Mensagem;
import java.util.List;

public interface MensagemRepository extends JpaRepository<Mensagem, Long> {
    List<Mensagem> findByConversaIdOrderByDataEnvioAsc(Long conversaId);
}
