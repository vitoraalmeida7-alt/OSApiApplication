
package br.dev.borges.OSApiApplication.domain.service;

import br.dev.borges.OSApiApplication.StatusOrdemServico;
import br.dev.borges.OSApiApplication.domain.exception.DomainException;
import br.dev.borges.OSApiApplication.domain.model.OrdemServico;
import br.dev.borges.OSApiApplication.domain.repository.OrdemServicoRepository;
import java.time.LocalDateTime;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

@Service
public class OrdemServicoService {
    
    @Autowired
    private OrdemServicoRepository ordemServicoRepository;
    
    public OrdemServico criar(OrdemServico ordemServico)
    {
        ordemServico.setStatus(StatusOrdemServico.ABERTA);
        ordemServico.setDataAbertura(LocalDateTime.now());
        
        return ordemServicoRepository.save(ordemServico);
    }
    
    public OrdemServico salvar(OrdemServico os){
        return ordemServicoRepository.save(os);
    }
    
    public void apagar(Long id){
        ordemServicoRepository.deleteById(id);
    }
    /*
    @param ordemServicoID
    @param status
    @return Optional<OrdemServico> or throw if not found.
            
    */
    public Optional<OrdemServico> atualizaStatus(Long ordemServicoID, StatusOrdemServico status){
        
        Optional<OrdemServico> optOrdemServico = ordemServicoRepository.findById(ordemServicoID);
        
        if(optOrdemServico.isPresent()){
            
            OrdemServico ordemServico = optOrdemServico.get();  
            
            if (ordemServico.getStatus()==StatusOrdemServico.ABERTA
                    && status != StatusOrdemServico.ABERTA){
                
                ordemServico.setStatus(status);
                ordemServico.setDataFinalizacao(LocalDateTime.now());
                ordemServicoRepository.save(ordemServico);
                return Optional.of(ordemServico);
            }
            else{
                return Optional.empty();
            }
        }
        else {
            throw new DomainException("Não existe OS com o id" + ordemServicoID);
        }
    }
}
