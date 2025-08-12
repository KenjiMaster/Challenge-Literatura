package com.daniel.literatura.model;

import jakarta.persistence.*;

import java.util.List;
import java.util.stream.Collectors;

@Entity
@Table(name = "autores")
public class Autor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private Integer fechaNacimiento;
    private Integer fechaMuerte;
    @OneToMany(mappedBy = "autor" , fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    private List<Libro> librosList;

    public Autor(AutorDatos autor) {
        this.nombre = autor.nombre();
        this.fechaNacimiento = autor.fechaNacimiento();
        this.fechaMuerte = autor.fechaMuerte();
    }

    public Autor(){}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(Integer fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public Integer getFechaMuerte() {
        return fechaMuerte;
    }

    public void setFechaMuerte(Integer fechaMuerte) {
        this.fechaMuerte = fechaMuerte;
    }

    public List<Libro> getLibrosList() {
        return librosList;
    }

    public void setLibrosList(List<Libro> librosList) {
        this.librosList = librosList;
    }

    @Override
    public String toString() {
        return "\nAutor: "+getNombre()+"\nFecha de nacimiento: "+getFechaNacimiento()+"\nFecha de fallecimiento: "+getFechaMuerte()+"\nLibros: "+getLibrosList().stream().map(l -> l.getTitulo()).collect(Collectors.toList());
    }
}
