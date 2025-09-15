package bicicletas;

import java.time.LocalDate;

public class BicicletaElectrica extends Bicicleta {

    private double capacidadBateria;
    private double nivelCargaActualPorcentaje;
    private int potenciaMotorWatts;
    private boolean asistenciaPedaleo;
    private double velocidadMaximaKmH;
    private boolean gpsIntegrado;
    private boolean bluetoothDisponible;

    public BicicletaElectrica(String marca, String modelo, double pesoKg, String numeroSerie, LocalDate fechaRegistro, double capacidadBateria, int potenciaMotorWatts) {
        super(marca, modelo, pesoKg, numeroSerie, fechaRegistro);
        this.capacidadBateria = capacidadBateria;
        this.potenciaMotorWatts = potenciaMotorWatts;
        this.nivelCargaActualPorcentaje = 100.0;
        this.asistenciaPedaleo = true;
    }
    public double calcularAutonomiaRestanteKm() {
        double autonomia = (this.capacidadBateria * (this.nivelCargaActualPorcentaje / 100.0)) * 2.5;
        return Math.round(autonomia * 100.0) / 100.0;
    }

    @Override
    public void mostrarEstado() {
        System.out.println("---- BICICLETA ELÉCTRICA ----");
        System.out.println("ID: " + idInternoSistema + " | Serie: " + numeroSerie);
        System.out.println("Marca/Modelo: " + marca + " " + modelo);
        System.out.println("Estado Actual: " + estadoActual);
        System.out.println("Nivel de Batería: " + nivelCargaActualPorcentaje + "%");
        System.out.println("Autonomía Restante: " + calcularAutonomiaRestanteKm() + " km");
        System.out.println("----------------------------");
    }
}