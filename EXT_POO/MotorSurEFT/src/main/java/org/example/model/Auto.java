package org.example.model;

public class Auto extends Vehiculo {
    private int puertas;
    private String combustible;

    public Auto(String patente, String marca, String modelo, int anio, int kilometraje, String estado, Propietario propietario, int puertas, String combustible) {
        super(patente, marca, modelo, anio, kilometraje, estado, propietario);
        this.puertas = puertas;
        this.combustible = combustible;
    }

    @Override
    public String getTipo() { return "AUTO"; }

    @Override
    public double calcularCostoMantencion() {
        double base = 45000;
        if ("Diésel".equalsIgnoreCase(combustible)) return base + 12000;
        if ("Eléctrico".equalsIgnoreCase(combustible)) return base - 10000;
        return base;
    }

    public int getPuertas() { return puertas; }
    public void setPuertas(int puertas) { this.puertas = puertas; }
    public String getCombustible() { return combustible; }
    public void setCombustible(String combustible) { this.combustible = combustible; }
}
