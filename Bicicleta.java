package bicicletas;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public abstract class Bicicleta {
    protected String marca;
    protected String modelo;
    protected double pesoKg;
    protected String tipoCuadro;
    protected double tamanioRuedaPulgadas;
    protected double kilometrajeTotalKm;
    protected LocalDate fechaUltimoMantenimiento;
    protected boolean necesitaServicio;
    protected String estadoActual;
    protected String numeroSerie;
    protected String idInternoSistema;
    protected LocalDate fechaRegistro;
    public Bicicleta(String marca, String modelo, double pesoKg, String numeroSerie, LocalDate fechaRegistro) {
        this.marca = marca;
        this.modelo = modelo;
        this.pesoKg = pesoKg;
        this.numeroSerie = numeroSerie;
        this.fechaRegistro = fechaRegistro;
        this.estadoActual = "disponible";
        this.kilometrajeTotalKm = 0.0;
        this.necesitaServicio = false;
        this.idInternoSistema = " bici-" + numeroSerie;
    }

    public abstract void mostrarEstado();
    public void registrarMantenimiento(LocalDate fechaMantenimiento) {
        this.fechaUltimoMantenimiento = fechaMantenimiento;
        this.estadoActual = "disponible";
        this.necesitaServicio = false;
        System.out.println("Mantenimiento registrado para la bicicleta " + this.numeroSerie + " en la fecha " + fechaMantenimiento);
    }
    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public String getNumeroSerie() { return numeroSerie; }
    public String getEstadoActual() { return estadoActual; }
    public void setEstadoActual(String estadoActual) { this.estadoActual = estadoActual; }
}