package com.example.biblioexpress.repository;
import com.example.biblioexpress.model.*;
import org.springframework.stereotype.Repository;
import java.util.HashMap;
import java.util.Map;

@Repository
public class BibliotecaRepository {

    private final Map<String, Material> materiales = new HashMap<>();
    private final Map<Integer, Socio> socios = new HashMap<>();
    private final Map<String, Prestamo> prestamosActivos = new HashMap<>();

    public BibliotecaRepository() {

        // Datos de libros y revistas
        materiales.put("L01",
                new Libro("L01", "Clean Code", true, "Robert C. Martin"));

        materiales.put("L02",
                new Libro("L02", "Effective Java", true, "Joshua Bloch"));

        materiales.put("R01",
                new Revista("R01", "Java Magazine", true, 45));

        // Datos de socios
        socios.put(1, new SocioRegular(1, "Maria Vera"));
        socios.put(2, new SocioPremium(2, "Agostina Diaz"));
    }

    public Map<String, Material> getMateriales() {
        return materiales;
    }

    public Map<Integer, Socio> getSocios() {
        return socios;
    }

    public void guardarPrestamo(String codigo, Prestamo prestamo) {
        prestamosActivos.put(codigo, prestamo);
    }

    public Prestamo buscarPrestamo(String codigo) {
        return prestamosActivos.get(codigo);
    }

    public void eliminarPrestamo(String codigo) {
        prestamosActivos.remove(codigo);
    }
}
