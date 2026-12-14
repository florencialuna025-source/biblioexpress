
package com.example.biblioexpress.dto;

import com.example.biblioexpress.model.Libro;
import com.example.biblioexpress.model.Material;
import com.example.biblioexpress.model.Revista;

public class MaterialResponse {

    private String codigo;
    private String titulo;
    private boolean disponible;
    private String tipo;
    private String detalleExtra;

    public MaterialResponse(Material material) {
        this.codigo = material.getCodigo();
        this.titulo = material.getTitulo();
        this.disponible = material.isDisponible();

        if (material instanceof Libro libro) {
            this.tipo = "Libro";
            this.detalleExtra = "Autor: " + libro.getAutor();

        } else if (material instanceof Revista revista) {
            this.tipo = "Revista";
            this.detalleExtra = "Edición N°: " + revista.getNumeroEdicion();
        }
    }

    public String getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public String getTipo() {
        return tipo;
    }

    public String getDetalleExtra() {
        return detalleExtra;
    }
}