package cl.duoc.playnow.examen_final.model;

import java.time.LocalDate;

    /**
     * Representa a cualquier dueño de una consola registrada por el local.
     */
    public class Duenio{
        protected String rut;
        protected String nombreCompleto;
        protected int telefono;
        protected LocalDate fecha_nacimiento;


        /**
         * Constructor sin parámetros, requerido para reconstruir objetos.
         */

    public Duenio() {
    }

    public Duenio(String rut, String nombreCompleto, int telefono, LocalDate fecha_nacimiento) {
        this.rut = rut;
        this.nombreCompleto = nombreCompleto;
        this.telefono = telefono;
        this.fecha_nacimiento = fecha_nacimiento;
    }

    public String getRut() {
            return rut;
        }
    public void setRut(String rut) {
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
        if (telefono < 8 || telefono > 10) {
            throw new IllegalArgumentException("La telefono debe ser de 9 digitos");
        }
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


