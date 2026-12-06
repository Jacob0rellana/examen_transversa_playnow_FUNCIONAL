package cl.duoc.playnow.examen_final.model;

import java.time.LocalDate;

/**
 * Representa a cualquier consola registrada por el local.
 * Define los datos comunes y delega en cada tipo de consola el cálculo del
 * costo de mantencion.
 */
public abstract class Consola extends Duenio{
    protected int idConsola;
    protected String codigoFabrica;
    protected String marca;
    protected int anioFabricacion;
    protected String modelo;
    protected LocalDate fecha_ultima_mantencion;
    protected String nombreConsola;
    protected String estado;
    /**
     * Constructor sin parámetros, requerido para reconstruir objetos.
     */
    protected Consola() {
    }

    public Consola(int idConsola, String codigoFabrica, String marca, int anioFabricacion, String modelo, LocalDate fecha_ultima_mantencion, String nombreConsola, String estado) {
        this.idConsola = idConsola;
        this.codigoFabrica = codigoFabrica;
        this.marca = marca;
        this.anioFabricacion = anioFabricacion;
        this.modelo = modelo;
        this.fecha_ultima_mantencion = fecha_ultima_mantencion;
        this.nombreConsola = nombreConsola;
        this.estado = estado;
    }

    public int getIdConsola() {
        return idConsola;
    }

    public void setIdConsola(int idConsola) {
        if (idConsola > 0) {
            throw new IllegalArgumentException("El id de la Consola debe ser mayor a 0");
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
        if (anioFabricacion < 1970 || anioFabricacion >= 2027) {
            throw new IllegalArgumentException("El año de fabricacion no puede ser menor a 1971 y mayor a 2027.");
        }
        this.anioFabricacion = anioFabricacion;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        if (modelo.equalsIgnoreCase("Antiguo") || modelo.equalsIgnoreCase("Nuevo") ) {
            this.modelo = modelo;
        }else{
            throw new IllegalArgumentException("El modelo solo puede ser Antiguo o Nuevo.");
        }
    }

    public LocalDate getFecha_ultima_mantencion() {
        return fecha_ultima_mantencion;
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

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if (estado.equalsIgnoreCase("Recibido") || estado.equalsIgnoreCase("En Revisión") || estado.equalsIgnoreCase("En Mantenimiento") || estado.equalsIgnoreCase("Mantenimiento Completo") || estado.equalsIgnoreCase("Obsoleto") || estado.equalsIgnoreCase("Reparable") || estado.equalsIgnoreCase("Reparado") || estado.equalsIgnoreCase("En Funcionamiento") || estado.equalsIgnoreCase("Activo") ) {
            throw new IllegalArgumentException( "El estado de la consola no puede ser nulo." + '\'' +  "Debe ser uno de los siguientes: Recibido, En Revisión, En Mantenimiento, Mantenimiento Completo, Obsoleto, Reparable, Reparado, En Funcionamiento U Activo.");
        }
        this.estado = estado;
    }

    /**
     * Calcula el costo de la mantencion según las reglas propias de cada tipo de consola.
     *
     * @return costo de la mantencion en pesos
     */
    public abstract double calcularCostoMantencion();

    public double getCosto(){ return calcularCostoMantencion();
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
                ", estado = '" + estado + '\'' +
                ']';
    }

}
