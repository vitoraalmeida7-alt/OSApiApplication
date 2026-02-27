
package br.dev.borges.OSApiApplication.domain.service;

import br.dev.borges.OSApiApplication.domain.model.Cliente;
import br.dev.borges.OSApiApplication.domain.repository.ClienteRepository;
import br.dev.borges.OSApiApplication.domain.exception.DomainException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ClienteService 
{
    @Autowired
    private ClienteRepository clienteRepository;
    
    public Cliente salvar(Cliente cliente)
    {
        Cliente clienteExistente = clienteRepository.findByEmail(cliente.getEmail());
        
        if(clienteExistente != null && !clienteExistente.equals(cliente))
        {
            throw new DomainException("já existe um cliente cadastrado com esse email");
        }
        
        return clienteRepository.save(cliente);
    }
    public void excluir(Long clienteId)
    {
        clienteRepository.deleteById(clienteId);
    }
}
