package com.acrux95.apirest_prod.repository;

import com.acrux95.apirest_prod.entity.Autor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AutorRepository extends JpaRepository<Autor, Long> {
}
