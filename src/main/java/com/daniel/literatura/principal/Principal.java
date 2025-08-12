package com.daniel.literatura.principal;

import com.daniel.literatura.model.Autor;
import com.daniel.literatura.model.DatosApi;
import com.daniel.literatura.model.Libro;
import com.daniel.literatura.model.LibroDatos;
import com.daniel.literatura.repository.AutoresRepository;
import com.daniel.literatura.repository.LibrosRepository;
import com.daniel.literatura.service.ConsumoAPI;
import com.daniel.literatura.service.ConvierteDatos;

import java.util.*;

public class Principal {
    private final String URL_BASE = "https://gutendex.com/books/?search=";
    private AutoresRepository autoresRepository;
    private LibrosRepository librosRepository;
    private Scanner teclado = new Scanner(System.in);
    private ConsumoAPI consumoAPI = new ConsumoAPI();
    private ConvierteDatos conversor = new ConvierteDatos();

    public Principal(AutoresRepository repository, LibrosRepository lrepository){
        this.autoresRepository = repository;
        this.librosRepository = lrepository;
    }

    public void mostrarMenu(){
        Integer opcion = -1;
        String menu = """
                \n----------------------------------------------------------
                Elija la opcion a travez de su numero:
                1 - Buscar libro por titulo
                2 - Listar libros registrados
                3 - Listar autores registrados
                4 - Listar autores vivos en un determinado año
                5 - Listar libros por idioma
                0 - Salir
                """;
        while (opcion != 0){
            System.out.println(menu);
            opcion = teclado.nextInt();
            teclado.nextLine();

            switch (opcion){
                case 1:
                    buscarLibroPorTitulo();
                    break;
                case 2:
                    buscarTodosLosLibros();
                    break;
                case 3:
                    buscarTodosLosAutores();
                    break;
                case 4:
                    buscarAutoresVivos();
                    break;
                case 5:
                    buscarLibrosPorIdioma();
                    break;
                case 0:
                    opcion = 0;
                    break;
                default:
                    System.out.println("Opcion no valida");
                    break;
            }
        }
    }

    private void buscarLibroPorTitulo(){
        try{
            System.out.print("Ingrese el nombre del libro que desea buscar: ");
            String nombreLibro = teclado.nextLine();
            String enlace = URL_BASE + nombreLibro.replace(" ","+");
            String json = consumoAPI.obtenerDatos(enlace);
            DatosApi datosApi = conversor.obtenerDatos(json, DatosApi.class);
            LibroDatos libroDatos = datosApi.libros().get(0);
            Libro libro = new Libro(libroDatos);
            Optional<Libro> l = librosRepository.findByTitulo(libro.getTitulo());
            if (!l.isPresent()){
                Autor autor = libro.getAutor();
                Optional<Autor> a = autoresRepository.findByNombre(autor.getNombre());
                if (a.isPresent()){
                    libro.setAutor(a.get());
                    librosRepository.save(libro);
                }else{
                    autor.setLibrosList(new ArrayList<>(Arrays.asList(libro)));
                    System.out.println(libro);
                    autoresRepository.save(autor);
                }
            } else{
                System.out.println("No se puede registrar el mismo libro dos veces");
            }

        } catch (IndexOutOfBoundsException e){
            System.out.println("Libro no encontrado");
        }

    }

    private void buscarTodosLosLibros(){
        List<Libro> libroList = autoresRepository.bucarTodosLosLibros();
        libroList.forEach(System.out::println);
    }

    private void buscarTodosLosAutores(){
        List<Autor> autores = autoresRepository.findAll();
        autores.forEach(System.out::println);
    }

    private void buscarAutoresVivos(){
        System.out.print("Ingrese en año del autor que desea buscar: ");
        Integer year = teclado.nextInt();
        List<Autor> autors = autoresRepository.buscarAutoresVivos(year);
        autors.forEach(System.out::println);
    }

    private void buscarLibrosPorIdioma(){
        System.out.println("""
                Ingrese el idioma para buscar los libros:
                es - español
                en - ingles
                fr - frances
                pt - portugues
                """);
        String idioma = teclado.nextLine();
        List<Libro> libroList = librosRepository.findByIdioma(idioma);
        libroList.forEach(System.out::println);
    }
}
