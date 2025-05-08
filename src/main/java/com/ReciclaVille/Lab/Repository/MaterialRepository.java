package com.ReciclaVille.Lab.Repository;

import com.ReciclaVille.Lab.Model.Material;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MaterialRepository extends JpaRepository<Material, Long> {
}
