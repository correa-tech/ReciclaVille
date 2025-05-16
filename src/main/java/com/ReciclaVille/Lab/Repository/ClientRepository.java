package com.ReciclaVille.Lab.Repository;

import com.ReciclaVille.Lab.Model.Client;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ClientRepository extends JpaRepository<Client, Long> {

    public Optional<Client> findByCnpj (String cnpj);


}
