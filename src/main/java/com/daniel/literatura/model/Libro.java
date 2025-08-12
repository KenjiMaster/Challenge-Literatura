package com.daniel.literatura.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "Libros")
public class Libro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true)
    private String titulo;
    @ManyToOne
    private Autor autor;
    private String idioma;
    private Integer cantidadDescargas;

    public Libro(LibroDatos salida) {
        this.titulo = salida.titulo();
        this.autor = new Autor(salida.autor().get(0));
        this.idioma = salida.idioma().get(0);
        this.cantidadDescargas = salida.numeroDescargas();
    }

    public Libro(){}


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public Integer getCantidadDescargas() {
        return cantidadDescargas;
    }

    public void setCantidadDescargas(Integer cantidadDescargas) {
        this.cantidadDescargas = cantidadDescargas;
    }

    @Override
    public String toString() {
        return "\n----- LIBRO -----\nTitulo: "+getTitulo()+"\nAutor: "+autor.getNombre()+"\nIdioma: "+getIdioma()+"\nNumero de descargas: "+getCantidadDescargas()+"\n-----------------";
    }
}
