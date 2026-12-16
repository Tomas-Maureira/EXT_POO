package org.example.model;

public class Camion extends Vehiculo {
    private double capacidadCarga;
    private int ejes;

    public Camion(String patente, String marca, String modelo, int anio, int kilometraje, String estado, Propietario propietario, double capacidadCarga, int ejes) {
        super(patente, marca, modelo, anio, kilometraje, estado, propietario);
        this.capacidadCarga = capacidadCarga;
        this.ejes = ejes;
    }

    @Override
    public String getTipo() { return "CAMION"; }

    @Override
    public double calcularCostoMantencion() {
        return 80000 + (15000 * ejes);
    }

    public double getCapacidadCarga() { return capacidadCarga; }
    public void setCapacidadCarga(double capacidadCarga) { this.capacidadCarga = capacidadCarga; }
    public int getEjes() { return ejes; }
    public void setEjes(int ejes) { this.ejes = ejes; }
}
