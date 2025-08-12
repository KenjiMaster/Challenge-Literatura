package com.daniel.literatura.repository;

import com.daniel.literatura.model.Autor;
import com.daniel.literatura.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface AutoresRepository extends JpaRepository<Autor,Long> {
    @Query(value = "SELECT * FROM libros",nativeQuery = true)
    List<Libro> bucarTodosLosLibros();

    Optional<Autor> findByNombre(String nombre);

    @Query("SELECT a FROM Autor a WHERE a.fechaNacimiento < :year AND a.fechaMuerte > :year")
    List<Autor> buscarAutoresVivos(Integer year);

}
