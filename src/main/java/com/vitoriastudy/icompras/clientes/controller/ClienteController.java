package com.vitoriastudy.icompras.clientes.controller;

import com.vitoriastudy.icompras.clientes.model.Cliente;
import com.vitoriastudy.icompras.clientes.repositories.ClienteRepository;
import com.vitoriastudy.icompras.clientes.services.ClienteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static org.hibernate.Hibernate.map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    @PostMapping
    public ResponseEntity<Cliente> salvar(@RequestBody Cliente cliente){
        Cliente clienteSalvo = clienteService.salvar(cliente);
        return ResponseEntity.ok().body(clienteSalvo);
    }

    @GetMapping("{codigo}")
    public ResponseEntity<Cliente> obterdados(@PathVariable Long codigo){
    return clienteService
            .buscarPorcodigo(codigo)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
    }
}
