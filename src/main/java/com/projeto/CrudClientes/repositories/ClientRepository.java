package com.projeto.CrudClientes.repositories;

import com.projeto.CrudClientes.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {

}
