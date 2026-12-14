
package com.example.biblioexpress.model;

public class Prestamo {

    private Material material;
    private Socio socio;

    public Prestamo() {
    }

    public Prestamo(Material material, Socio socio) {
        this.material = material;
        this.socio = socio;
    }

    public Material getMaterial() {
        return material;
    }

    public void setMaterial(Material material) {
        this.material = material;
    }

    public Socio getSocio() {
        return socio;
    }

    public void setSocio(Socio socio) {
        this.socio = socio;
    }
}
