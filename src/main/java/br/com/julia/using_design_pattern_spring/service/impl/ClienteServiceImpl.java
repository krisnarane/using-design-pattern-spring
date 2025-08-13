package br.com.julia.using_design_pattern_spring.service.impl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.julia.using_design_pattern_spring.model.Cliente;
import br.com.julia.using_design_pattern_spring.model.Endereco;
import br.com.julia.using_design_pattern_spring.repository.ClienteRepository;
import br.com.julia.using_design_pattern_spring.repository.EnderecoRepository;
import br.com.julia.using_design_pattern_spring.service.ClienteService;
import br.com.julia.using_design_pattern_spring.service.ViaCepService;

/**
 * Implementação da <b>Strategy</b> {@link ClienteService}, a qual pode ser
 * injetada pelo Spring (via {@link Autowired}). Com isso, como essa classe é um
 * {@link Service}, ela será tratada como um <b>Singleton</b>.
 */

@Service
public class ClienteServiceImpl implements ClienteService{

    // Singleton: Injetar os componentes do Spring com @Autowired.
	@Autowired
	private ClienteRepository clienteRepository;
	@Autowired
	private EnderecoRepository enderecoRepository;
	@Autowired
	private ViaCepService viaCepService;
	
	// Strategy: Implementar os métodos definidos na interface.
	// Facade: Abstrair integrações com subsistemas, provendo uma interface simples.


    @Override
    public Iterable<Cliente> buscarTodos() {
       return clienteRepository.findAll();
    }

    @Override
    public Cliente buscarPorId(Long id) {
        Optional<Cliente> cliente = clienteRepository.findById(id);
        return cliente.get();
    }

    @Override
    public void inserir(Cliente cliente) {
        salvarClienteComCep(cliente);
    }

    @Override
    public void atualizar(Long id, Cliente cliente) {
       // buscar cliente por id, caso exista
       Optional<Cliente> clienteBD = clienteRepository.findById(id);
       if (clienteBD.isPresent()) {
            salvarClienteComCep(cliente);
       }
    }

    @Override
    public void deletar(Long id) {
        // deletar cliente por id
        clienteRepository.deleteById(id);
    }
     
    private void salvarClienteComCep(Cliente cliente){
        // verificar se o endereço do cliente ja existe pelo CEP
        String cep = cliente.getEndereco().getCep();
        Endereco endereco = enderecoRepository.findById(cep).orElseGet(() -> {
            // caso não exista, integrar com o viacep e persistir o retorno.
            Endereco novoEndereco = viaCepService.consultarCep(cep);
            enderecoRepository.save(novoEndereco);
            return novoEndereco;
        });

        cliente.setEndereco(endereco);
        // inserie cliente, vinculado ao endereco (novo ou existente)
        clienteRepository.save(cliente);
    }
}
