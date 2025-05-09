package com.ReciclaVille.Lab.Repository;

import com.ReciclaVille.Lab.Model.Statements;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeclarationRepository extends JpaRepository<Statements, Long> {
}
