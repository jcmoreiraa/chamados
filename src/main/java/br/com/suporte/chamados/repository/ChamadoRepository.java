
package br.com.suporte.chamados.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import br.com.suporte.chamados.model.Chamado;
import br.com.suporte.chamados.model.Prioridade;
import br.com.suporte.chamados.model.Status;
import java.util.List;

public interface ChamadoRepository extends JpaRepository<Chamado, Integer> {
   
   public List<Chamado> findBySetorIgnoreCase(String setor);
   public List<Chamado> findByPrioridadeAndStatusNot(Prioridade prioridade, Status status);
   public List<Chamado> findByPrioridade(Prioridade prioridade);
   public List<Chamado> findByTituloContainingIgnoreCase(String titulo);
   public long countByStatus(Status status);
}