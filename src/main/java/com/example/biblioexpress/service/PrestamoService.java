
package com.example.biblioexpress.service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.example.biblioexpress.model.Material;
import com.example.biblioexpress.model.Prestamo;
import com.example.biblioexpress.model.Socio;
import com.example.biblioexpress.repository.BibliotecaRepository;
import com.example.biblioexpress.strategy.MultaStrategy;

@Service
public class PrestamoService {

    private final BibliotecaRepository repository;
    private final MultaStrategy multaNormal;
    private final MultaStrategy multaCampania;
    private final MultaStrategy multaFinDeSemana;

    public PrestamoService(
            BibliotecaRepository repository,
            @Qualifier("multaNormal") MultaStrategy multaNormal,
            @Qualifier("multaCampania") MultaStrategy multaCampania,
            @Qualifier("multaFinDeSemana") MultaStrategy multaFinDeSemana) {

        this.repository = repository;
        this.multaNormal = multaNormal;
        this.multaCampania = multaCampania;
        this.multaFinDeSemana = multaFinDeSemana;
    }

    // PRESTAR MATERIAL
    public String prestarMaterial(String codigoMaterial, int idSocio) {

        Material material = repository.getMateriales().get(codigoMaterial);
        Socio socio = repository.getSocios().get(idSocio);

        if (material == null) {
            return "Error: Material no encontrado.";
        }

        if (socio == null) {
            return "Error: Socio no encontrado.";
        }

        if (!material.isDisponible()) {
            return "Error: El material ya se encuentra prestado.";
        }

        // Registrar el préstamo
        Prestamo prestamo = new Prestamo(material, socio);

        repository.guardarPrestamo(codigoMaterial, prestamo);

        // Actualizar disponibilidad
        material.setDisponible(false);

        return "Préstamo exitoso. Material: "
                + material.getTitulo()
                + " | Socio: " + socio.getNombre();
    }

    // DEVOLVER MATERIAL
    public String devolverMaterial(
            String codigoMaterial,
            int idSocio,
            int diasAtraso,
            String tipoEstrategia) {

        Material material = repository.getMateriales().get(codigoMaterial);
        Socio socio = repository.getSocios().get(idSocio);

        if (material == null) {
            return "Error: Material no encontrado.";
        }

        if (socio == null) {
            return "Error: Socio no encontrado.";
        }

        if (diasAtraso < 0) {
            return "Error: Los días de atraso no pueden ser negativos.";
        }

        // Buscar préstamo activo
        Prestamo prestamo = repository.buscarPrestamo(codigoMaterial);

        if (prestamo == null) {
            return "Error: No existe un préstamo activo para este material.";
        }

        // Comprobar que el socio sea quien recibió el material
        if (prestamo.getSocio().getId() != socio.getId()) {
            return "Error: El material pertenece a otro préstamo.";
        }

        //estrategia 
       MultaStrategy estrategia;
       if (tipoEstrategia == null || tipoEstrategia.equalsIgnoreCase("normal")) {
          estrategia = multaNormal;

        } else if (tipoEstrategia.equalsIgnoreCase("campania")) {
         estrategia = multaCampania;
        } else if (tipoEstrategia.equalsIgnoreCase("findesemana")) {
          estrategia = multaFinDeSemana;
        } else {
         return "Error: Estrategia de multa no válida.";
         }

        // Calcular multa
        double multaBase = estrategia.calcular(diasAtraso);

        // Aplicar beneficio del socio
        double multaFinal = socio.aplicarBeneficio(multaBase);

        // Actualizar estado del préstamo
        material.setDisponible(true);
        repository.eliminarPrestamo(codigoMaterial);

        return "Devolución registrada."
                + " | Socio: " + socio.getNombre()
                + " | Multa base: $" + multaBase
                + " | Multa final: $" + multaFinal;
    }

    // ELIMINAR DNIS DUPLICADOS
    public Set<String> depurarDnis(List<String> dnisEntrada) {

        if (dnisEntrada == null) {
            return new HashSet<>();
        }

        return new HashSet<>(dnisEntrada);
    }
}