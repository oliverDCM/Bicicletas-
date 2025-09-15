package bicicletas;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("Iniciando Sistema de Gestión de Bicicletas UrbanBike...");
        List<Bicicleta> flota = new ArrayList<>();
        flota.add(new BicicletaElectrica("Trek", "Powerfly 4", 24.5, "ELEC-001", LocalDate.of(2024, 1, 10), 13.4, 250));
        flota.add(new BicicletaMecanica("Specialized", "Rockhopper", 14.2, "MEC-001", LocalDate.of(2023, 5, 20), 18, "Disco Hidráulico"));
        flota.add(new BicicletaElectrica("Giant", "Trance X E+", 25.1, "ELEC-002", LocalDate.of(2024, 3, 15), 16.0, 500));
        flota.add(new BicicletaMecanica("GW", "Ocelot", 15.0, "MEC-002", LocalDate.of(2022, 11, 30), 21, "V-Brake"));
        System.out.println("\n===== FLOTA INICIAL DE BICICLETAS =====");
        for (Bicicleta bici : flota) {
            bici.mostrarEstado();
        }
        System.out.println("\n===== SIMULACIÓN DE MANTENIMIENTO =====");
        Bicicleta biciParaMantenimiento = flota.get(1);
        System.out.println("La bicicleta " + biciParaMantenimiento.getNumeroSerie() + " ha entrado en mantenimiento.");
        biciParaMantenimiento.setEstadoActual("en mantenimiento");
        System.out.println("\nEstado antes de registrar el mantenimiento finalizado:");
        biciParaMantenimiento.mostrarEstado();
        biciParaMantenimiento.registrarMantenimiento(LocalDate.now());
        System.out.println("\nEstado después de finalizar el mantenimiento:");
        biciParaMantenimiento.mostrarEstado();
        System.out.println("\n===== ESTADO FINAL DE LA FLOTA =====");
        for (Bicicleta bici : flota) {
            bici.mostrarEstado();
        }
    }
}