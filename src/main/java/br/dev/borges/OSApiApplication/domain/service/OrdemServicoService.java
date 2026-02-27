
package br.dev.borges.OSApiApplication.domain.service;

import br.dev.borges.OSApiApplication.StatusOrdemServico;
import br.dev.borges.OSApiApplication.domain.model.OrdemServico;
import br.dev.borges.OSApiApplication.domain.repository.OrdemServicoRepository;
import java.time.LocalDateTime;
import org.springframework.beans.factory.annotation.Autowired;

public class OrdemServicoService {
    
    @Autowired
    private OrdemServicoRepository ordemServicoRepository;
    
    public OrdemServico criar(OrdemServico ordemServico)
    {
        ordemServico.setStatus(StatusOrdemServico.ABERTA);
        ordemServico.setDataAbertura(LocalDateTime.now());
        
        return ordemServicoRepository.save(ordemServico);
    }
}
