package cl.duoc.playnow.examen_final.model;

import java.time.LocalDate;
import java.util.Date;

/**
 * Consola portatil gestionada por el local.
 * Costo de mantencion: base $70.000; si se puede conectar a una tv, se le añade al costo base: $20.000.
 */
public class Portatil extends Consola implements CostoMantencion{

    private static final double COSTO_BASE = 70000;
    private static final double COSTO_ANIADIDO_POR_C_TV = 20000;

    private boolean seConectaTv;
    private String estadoBateria;
    private String estadoPantalla;

    /**
     * Constructor sin parámetros, requerido para reconstruir objetos.
     */
    public Portatil(String codigo, String marca, String anioFab, String modelo, LocalDate fechaUltimaMantencion, String nombreConsola, String estadoConsola, Boolean seConectaTv, String estadoBateria, String estadoPantalla) {
    }

    public Portatil(int idConsola, String codigoFabrica, String marca, int anioFabricacion, String modelo, LocalDate fecha_ultima_mantencion, String nombreConsola, String estadoConsola, int idDuenio, boolean seConectaTv, String estadoBateria, String estadoPantalla) {
        super(idConsola, codigoFabrica, marca, anioFabricacion, modelo, fecha_ultima_mantencion, nombreConsola, estadoConsola, idDuenio);
        this.seConectaTv = seConectaTv;
        this.estadoBateria = estadoBateria;
        this.estadoPantalla = estadoPantalla;
    }

    public Portatil(String codigo, String marca, int anioFab, String modelo, LocalDate fechaUltimaMantencion, String nombreConsola, String estadoConsola, boolean seConectaTv, String estadoBateria, String estadoPantalla) {
    }

    public Portatil(String codigo, String marca, int anioFab, String modelo, Date fechaUltimaMantencion, String nombreConsola, String estadoConsola, boolean seConectaTv, String estadoBateria, String estadoPantalla) {
    }

    public boolean isSeConectaTv() {
        return seConectaTv;
    }

    public void setSeConectaTv(boolean seConectaTv) {
        this.seConectaTv = seConectaTv;
    }

    public String getEstadoBateria() { return estadoBateria; }

    public void setEstadoBateria(String estadoBateria) { this.estadoBateria = estadoBateria; }

    public String getEstadoPantalla() { return estadoPantalla; }

    public void setEstadoPantalla(String estadoPantalla) { this.estadoPantalla = estadoPantalla; }

    @Override
    public double calcularCosto() {
        if (seConectaTv) {
            return COSTO_BASE + COSTO_ANIADIDO_POR_C_TV;
        }
        return COSTO_BASE;
    }

    @Override
    public String getTipo() {
        return "Portatil";
    }

    @Override
    public double calcularCostoMantencion() {
         return this.calcularCosto();
    }
}
