package cl.duoc.playnow.examen_final.model;

import java.sql.Date;
import java.time.LocalDate;

/**
 * Representa a cualquier consola registrada por el local.
 * Define los datos comunes y delega en cada tipo de consola el cálculo del
 * costo de mantencion.
 */
public abstract class Consola{
    protected int idConsola;
    protected String codigoFabrica;
    protected String marca;
    protected int anioFabricacion;
    protected String modelo;
    protected LocalDate fecha_ultima_mantencion;
    protected String nombreConsola;
    protected String estadoConsola;
    protected String rutDuenioConsola;
    protected boolean tieneDescuento;

    /**
     * Constructor sin parámetros, requerido para reconstruir objetos.
     */
    protected Consola() {
    }

    public Consola(int idConsola, String codigoFabrica, String marca, int anioFabricacion, String modelo, LocalDate fecha_ultima_mantencion, String nombreConsola, String estadoConsola, String rutDuenioConsola) {
        this.idConsola = idConsola;
        this.codigoFabrica = codigoFabrica;
        this.marca = marca;
        this.anioFabricacion = anioFabricacion;
        this.modelo = modelo;
        this.fecha_ultima_mantencion = fecha_ultima_mantencion;
        this.nombreConsola = nombreConsola;
        this.estadoConsola = estadoConsola;
        this.rutDuenioConsola = rutDuenioConsola;
    }

    public int getIdConsola() {
        return idConsola;
    }

    public void setIdConsola(int idConsola) {
        if (idConsola <= 0) {
            throw new IllegalArgumentException("El id de la Consola debe ser mayor a 0.");
        }
        this.idConsola = idConsola;
    }
    public String getCodigoFabrica() {
        return codigoFabrica;
    }

    public void setCodigoFabrica(String codigoFabrica) {
        if (codigoFabrica == null || codigoFabrica.trim().isEmpty()) {
            throw new IllegalArgumentException("El código de fabrica no puede ser nulo ni vacío.");
        }
        this.codigoFabrica = codigoFabrica.trim();
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        if (marca == null || marca.trim().isEmpty()) {
            throw new IllegalArgumentException("La marca no puede ser nula.");
        }
        this.marca = marca;
    }

    public int getAnioFabricacion() {
        return anioFabricacion;
    }

    public void setAnioFabricacion(int anioFabricacion) {
        if (anioFabricacion < 1970) {
            throw new IllegalArgumentException("El año de fabricacion no puede ser menor a 1971.");
        }
        this.anioFabricacion = anioFabricacion;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        if (modelo != null && (modelo.equalsIgnoreCase("Antiguo") || modelo.equalsIgnoreCase("Nuevo"))) {
            this.modelo = modelo.trim();
        } else {
            throw new IllegalArgumentException("El modelo solo puede ser Antiguo o Nuevo.");
        }
    }
    public Date getFecha_ultima_mantencion() {
        return fecha_ultima_mantencion != null ? Date.valueOf(fecha_ultima_mantencion) : null;
    }

    public void setFecha_ultima_mantencion(LocalDate fecha_ultima_mantencion) {
        this.fecha_ultima_mantencion = fecha_ultima_mantencion;
    }

    public String getNombreConsola() {
        return nombreConsola;
    }

    public void setNombreConsola(String nombreConsola) {
        if (nombreConsola == null || nombreConsola.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la consola no puese ser nulo.");
        }
        this.nombreConsola = nombreConsola;
    }

    public String getEstadoConsola() {
        return estadoConsola;
    }

    public void setEstadoConsola(String estadoConsola) {
        boolean estadoValido = estadoConsola != null && (
                estadoConsola.equalsIgnoreCase("Recibido")
                        || estadoConsola.equalsIgnoreCase("En Revisión")
                        || estadoConsola.equalsIgnoreCase("En Mantenimiento")
                        || estadoConsola.equalsIgnoreCase("Mantenimiento Completo")
                        || estadoConsola.equalsIgnoreCase("Obsoleto")
                        || estadoConsola.equalsIgnoreCase("Reparable")
                        || estadoConsola.equalsIgnoreCase("Reparado")
                        || estadoConsola.equalsIgnoreCase("En Funcionamiento")
                        || estadoConsola.equalsIgnoreCase("Activo")
        );

        if (!estadoValido) {
            throw new IllegalArgumentException(
                    "El estado de la consola no es válido. Debe ser: Recibido, En Revisión, En Mantenimiento, "
                            + "Mantenimiento Completo, Obsoleto, Reparable, Reparado, En Funcionamiento o Activo."
            );
        }
        this.estadoConsola = estadoConsola.trim();
    }

    public String getRutDuenioConsola() {
        return rutDuenioConsola;
    }

    public void setRutDuenioConsola(String rutDuenioConsola) {
        this.rutDuenioConsola = rutDuenioConsola;
    }

    /**
     * Calcula el costo de la mantencion según las reglas propias de cada tipo de consola.
     *
     * @return costo de la mantencion en pesos
     */

    public boolean isTieneDescuento() {
        return tieneDescuento;
    }

    public void setTieneDescuento(boolean tieneDescuento) {
        this.tieneDescuento = tieneDescuento;
    }

    public abstract double calcularCosto();

    public double getCosto(){ return calcularCosto();
    }
    /**
     * Retorna el nombre del tipo de consola (por ejemplo, "Mesa" o "Portatil").
     *
     * @return tipo de consola
     */
    public abstract String getTipo();

    @Override
    public String toString() {
        return "Consola[" +
                "idConsola = " + idConsola +
                ", codigoFabrica = '" + codigoFabrica + '\'' +
                ", marca = '" + marca + '\'' +
                ", anioFabricacion = " + anioFabricacion +
                ", modelo = '" + modelo + '\'' +
                ", fecha_ultima_mantencion = " + fecha_ultima_mantencion +
                ", nombreConsola = '" + nombreConsola + '\'' +
                ", estadoConsola = '" + estadoConsola + '\'' +
                ']';
    }

}
