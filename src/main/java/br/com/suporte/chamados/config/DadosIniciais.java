 package br.com.suporte.chamados.config;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import br.com.suporte.chamados.model.Chamado;
import br.com.suporte.chamados.model.Prioridade;
import br.com.suporte.chamados.model.Status;
import br.com.suporte.chamados.repository.ChamadoRepository;

@Configuration 
public class DadosIniciais {
    @Bean
    public CommandLineRunner commandLineRunner(ChamadoRepository chamadoRepository) {
        return args -> {
            if (chamadoRepository.count() == 0) {
                chamadoRepository.save(new Chamado( "Impressora não imprime", "Ana Souza", "Financeiro", Prioridade.ALTA, Status.ABERTO));
                chamadoRepository.save(new Chamado( "Sem acesso à rede", "Bruno Lima", "RH", Prioridade.ALTA, Status.EM_ANDAMENTO));
                chamadoRepository.save(new Chamado( "Troca de senha", "Carla Dias", "Comercial", Prioridade.BAIXA, Status.RESOLVIDO));
                chamadoRepository.save(new Chamado( "Computador fora da tomada", "Diego Reis", "Financeiro", Prioridade.ALTA, Status.ABERTO));
                chamadoRepository.save(new Chamado( "Conta bloqueada", "Elisa Prado", "Jurídico", Prioridade.ALTA, Status.RESOLVIDO));
                chamadoRepository.save(new Chamado( "Impressora sem toner", "Fábio Melo", "RH", Prioridade.BAIXA, Status.ABERTO));
                chamadoRepository.save(new Chamado( "Wi-Fi instável", "Gabi Nunes", "Marketing", Prioridade.MEDIA, Status.EM_ANDAMENTO));
                chamadoRepository.save(new Chamado( "Notebook não liga", "Hugo Alves", "Comercial", Prioridade.ALTA, Status.ABERTO));
                chamadoRepository.save(new Chamado( "Criar conta de acesso", "Iara Costa", "Marketing", Prioridade.MEDIA, Status.RESOLVIDO));
                chamadoRepository.save(new Chamado( "VPN não conecta", "João Pires", "TI", Prioridade.MEDIA, Status.ABERTO));
            }
        };
    }
};