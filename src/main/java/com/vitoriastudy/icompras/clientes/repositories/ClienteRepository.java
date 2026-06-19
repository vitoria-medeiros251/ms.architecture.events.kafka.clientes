package com.vitoriastudy.icompras.clientes.repositories;

import com.vitoriastudy.icompras.clientes.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente,Long> {
}
