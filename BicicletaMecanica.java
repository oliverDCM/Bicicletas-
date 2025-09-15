package bicicletas;

import java.time.LocalDate;

public class BicicletaMecanica extends Bicicleta {
    private int numeroVelocidades;
    private String tipoFrenos;
    private boolean tienePortaequipaje;

    public BicicletaMecanica(String marca, String modelo, double pesoKg, String numeroSerie, LocalDate fechaRegistro, int numeroVelocidades, String tipoFrenos) {
        super(marca, modelo, pesoKg, numeroSerie, fechaRegistro);
        this.numeroVelocidades = numeroVelocidades;
        this.tipoFrenos = tipoFrenos;
    }

    public String descripcionTecnica() {
        return "Bicicleta mecánica de " + this.numeroVelocidades + " velocidades con frenos de tipo " + this.tipoFrenos + ".";
    }

    @Override
    public void mostrarEstado() {
        System.out.println("---- BICICLETA MECÁNICA ----");
        System.out.println("ID: " + idInternoSistema + " | Serie: " + numeroSerie);
        System.out.println("Marca/Modelo: " + marca + " " + modelo);
        System.out.println("Estado Actual: " + estadoActual);
        System.out.println("Descripción: " + descripcionTecnica());
        System.out.println("--------------------------");
    }
}