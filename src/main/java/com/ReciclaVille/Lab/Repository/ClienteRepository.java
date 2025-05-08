package com.ReciclaVille.Lab.Repository;

import com.ReciclaVille.Lab.Model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {


}
