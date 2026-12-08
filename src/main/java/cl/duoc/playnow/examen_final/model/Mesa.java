package cl.duoc.playnow.examen_final.model;

import java.time.LocalDate;
import java.util.Date;

/**
 * Consola de mesa gestionada por el local. Participa en el servicio de mantencion.
 * Costo de mantencion: base $50.000; si esta cuenta con lector de disco se le añade $9.000 al costo base.
 */
public class Mesa extends Consola implements CostoMantencion {

    private static final double COSTO_BASE = 50000;
    private static final double COSTO_ANIADIDO_POR_L_DISCO = 9000;

    private int cantidadControles;
    private boolean lectorDisco;

    /**
     * Constructor sin parámetros, requerido para reconstruir objetos.
     */

    public Mesa(String codigo, String marca, String anioFab, String modelo, LocalDate fechaUltimaMantencion, String nombreConsola, String estadoConsola, int cantidadControles, boolean lectorDisco) {
    }

    public Mesa(int idConsola, String codigoFabrica, String marca, int anioFabricacion, String modelo, LocalDate fecha_ultima_mantencion, String nombreConsola, String estadoConsola, int idDuenio, int cantidadControles, boolean lectorDisco) {
        super(idConsola, codigoFabrica, marca, anioFabricacion, modelo, fecha_ultima_mantencion, nombreConsola, estadoConsola, idDuenio);
        this.cantidadControles = cantidadControles;
        this.lectorDisco = lectorDisco;
    }

    public Mesa(String codigo, String marca, int anioFab, String modelo, LocalDate fechaUltimaMantencion, String nombreConsola, String estadoConsola, int cantidadControles, boolean lectorDisco) {
    }

    public Mesa(String codigo, String marca, int anioFab, String modelo, Date fechaUltimaMantencion, String nombreConsola, String estadoConsola, int cantidadControles, boolean lectorDisco) {
    }

    public int getCantidadControles() {
        return cantidadControles;
    }

    public void setCantidadControles(int cantidadControles) {
        this.cantidadControles = cantidadControles;
    }

    public boolean isLectorDisco() {
        return lectorDisco;
    }

    public void setLectorDisco(boolean lectorDisco) {
        this.lectorDisco = lectorDisco;
    }

    @Override
    public double calcularCosto() {
        if (lectorDisco) {
            return COSTO_BASE + COSTO_ANIADIDO_POR_L_DISCO;
        }
        return COSTO_BASE;
    }

    @Override
    public String getTipo() {
        return "Mesa";
    }

    @Override
    public double calcularCostoMantencion() {
        return this.calcularCosto();
    }
}
