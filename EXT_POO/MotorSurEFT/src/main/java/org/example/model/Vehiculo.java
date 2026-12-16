package org.example.model;

public abstract class Vehiculo implements Calculable {
    private String patente;
    private String marca;
    private String modelo;
    private int anio;
    private int kilometraje;
    private String estado;
    private Propietario propietario;

    public Vehiculo(String patente, String marca, String modelo, int anio, int kilometraje, String estado, Propietario propietario) {
        this.patente = patente;
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.kilometraje = kilometraje;
        this.estado = estado;
        this.propietario = propietario;
    }

    public abstract String getTipo();

    public String getNombrePropietario() {
        return propietario != null ? propietario.getNombreCompleto() + " (" + propietario.getRut() + ")" : "";
    }

    public double getCostoCalculado() {
        return calcularCostoMantencion();
    }

    public String getPatente() { return patente; }
    public void setPatente(String patente) { this.patente = patente; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public int getAnio() { return anio; }
    public void setAnio(int anio) { this.anio = anio; }

    public int getKilometraje() { return kilometraje; }
    public void setKilometraje(int kilometraje) { this.kilometraje = kilometraje; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public Propietario getPropietario() { return propietario; }
    public void setPropietario(Propietario propietario) { this.propietario = propietario; }
}
