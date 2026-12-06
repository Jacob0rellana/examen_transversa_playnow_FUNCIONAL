package cl.duoc.playnow.examen_final.model;

import java.time.LocalDate;

    /**
     * Representa a cualquier dueño de una consola registrada por el local.
     */
    public abstract class Duenio {
        protected int rut;
        protected String nombreCompleto;
        protected int telefono;
        protected LocalDate fecha_nacimiento;
        /**
         * Constructor sin parámetros, requerido para reconstruir objetos.
         */
        protected Duenio() {
        }

    public Duenio(int rut, String nombreCompleto, int telefono, LocalDate fecha_nacimiento) {
            this.rut = rut;
            this.nombreCompleto = nombreCompleto;
            this.telefono = telefono;
            this.fecha_nacimiento = fecha_nacimiento;
    }

    public int getRut() {
            return rut;
        }

    public void setRut(int rut) {
            this.rut = rut;
        }

    public String getNombreCompleto() {
            return nombreCompleto;
        }

     public void setNombreCompleto(String nombreCompleto) {
         this.nombreCompleto = nombreCompleto;
     }

     public int getTelefono() {
         return telefono;
     }

     public void setTelefono(int telefono) {
         this.telefono = telefono;
     }

     public LocalDate getFecha_nacimiento() {
         return fecha_nacimiento;
     }

     public void setFecha_nacimiento(LocalDate fecha_nacimiento) {
         this.fecha_nacimiento = fecha_nacimiento;
     }

    @Override
    public String toString() {
        return "Duenio{" +
                "rut=" + rut +
                ", nombreCompleto='" + nombreCompleto + '\'' +
                ", telefono=" + telefono +
                ", fecha_nacimiento=" + fecha_nacimiento +
                '}';
    }
}


