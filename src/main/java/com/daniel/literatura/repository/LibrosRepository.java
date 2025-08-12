package com.daniel.literatura.repository;

import com.daniel.literatura.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface LibrosRepository extends JpaRepository<Libro,Long> {
    List<Libro> findByIdioma(String idioma);
    Optional<Libro> findByTitulo(String titulo);
}
