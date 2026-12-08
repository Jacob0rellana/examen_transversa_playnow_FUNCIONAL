package cl.duoc.playnow.examen_final.model;

import java.time.LocalDate;
import java.util.Date;

public class AnPiso extends Consola implements CostoMantencion {
    /**
     * Consola anclada al piso gestionada por el local. Participa en el servicio de mantencion.
     * Costo de mantencion: base $100.000.
     */
        private static final double COSTO_BASE = 100000;

        private String estadoControles;

        /**
         * Constructor sin parámetros, requerido para reconstruir objetos.
         */

     public AnPiso(String codigo, String marca, String anioFab, String modelo, LocalDate fechaUltimaMantencion, String nombreConsola, String estadoConsola, String estadoControles) {
     }

    public AnPiso(int idConsola, String codigoFabrica, String marca, int anioFabricacion, String modelo, LocalDate fecha_ultima_mantencion, String nombreConsola, String estadoConsola, int idDuenio, String estadoControles) {
        super(idConsola, codigoFabrica, marca, anioFabricacion, modelo, fecha_ultima_mantencion, nombreConsola, estadoConsola, idDuenio);
        this.estadoControles = estadoControles;
    }

    public AnPiso(String codigo, String marca, int anioFab, String modelo, LocalDate fechaUltimaMantencion, String nombreConsola, String estadoConsola, String estadoControles) {
    }

    public AnPiso(String codigo, String marca, int anioFab, String modelo, Date fechaUltimaMantencion, String nombreConsola, String estadoConsola, String estadoControles) {
    }


    public String getEstadoControles() {
        return estadoControles;
    }

    public void setEstadoControles(String estadoControles) {
        this.estadoControles = estadoControles;
    }

    @Override
        public double calcularCosto() {
        return COSTO_BASE;
        }

        @Override
        public String getTipo() {
            return "Anclada al piso";
        }

    @Override
    public double calcularCostoMantencion() {
        return this.calcularCosto();
    }
}
