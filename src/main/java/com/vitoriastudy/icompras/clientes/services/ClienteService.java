package com.vitoriastudy.icompras.clientes.services;

import com.vitoriastudy.icompras.clientes.model.Cliente;
import com.vitoriastudy.icompras.clientes.repositories.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ClienteService {
    private final ClienteRepository clienteRepository;

    public Cliente salvar(Cliente cliente){
        return clienteRepository.save(cliente);
    }

    public Optional<Cliente> buscarPorcodigo(Long id){
        return clienteRepository.findById(id);
    }}



