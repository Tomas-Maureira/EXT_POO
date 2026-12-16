package org.example.model;

public class Motocicleta extends Vehiculo {
    private int cilindrada;
    private String tipoUso;

    public Motocicleta(String patente, String marca, String modelo, int anio, int kilometraje, String estado, Propietario propietario, int cilindrada, String tipoUso) {
        super(patente, marca, modelo, anio, kilometraje, estado, propietario);
        this.cilindrada = cilindrada;
        this.tipoUso = tipoUso;
    }

    @Override
    public String getTipo() { return "MOTO"; }

    @Override
    public double calcularCostoMantencion() {
        double base = 28000;
        if (cilindrada > 250) return base + 7000;
        return base;
    }

    public int getCilindrada() { return cilindrada; }
    public void setCilindrada(int cilindrada) { this.cilindrada = cilindrada; }
    public String getTipoUso() { return tipoUso; }
    public void setTipoUso(String tipoUso) { this.tipoUso = tipoUso; }
}
