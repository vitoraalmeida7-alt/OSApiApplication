
package br.dev.borges.OSApiApplication.domain.repository;

import br.dev.borges.OSApiApplication.domain.model.OrdemServico;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrdemServicoRepository extends JpaRepository<OrdemServico, Long> 
{
    
}
