package cl.duoc.playnow.examen_final.model;

/**
 * Casa gestionada por la administradora.
 * Costo de arriendo: base $250.000; si cuenta con patio, recargo del 10%.
 */
public class Portatil extends Consola {

    private static final double COSTO_BASE = 250000;
    private static final double RECARGO_PATIO = 0.10;

    private boolean tienePatio;

    /**
     * Constructor sin parámetros, requerido para reconstruir objetos.
     */
    public Portatil(int id, String tipo, String codigo, double superficie, double habitacion, boolean tienepatio) {
    }

    public Portatil(String codigo, double superficie, int habitaciones, boolean tienePatio) {
        super(codigo, superficie, habitaciones);
        setTienePatio(tienePatio);
    }

    public Portatil(int id, String codigo, double superficie, int habitaciones, boolean tienePatio) {
        super(id, codigo, superficie, habitaciones);
        setTienePatio(tienePatio);
    }

    public boolean isTienePatio() {
        return tienePatio;
    }

    public void setTienePatio(boolean tienePatio) {
        this.tienePatio = tienePatio;
    }

    @Override
    public double calcularCostoArriendo() {
        if (tienePatio) {
            return COSTO_BASE + COSTO_BASE * RECARGO_PATIO;
        }
        return COSTO_BASE;
    }

    @Override
    public String getTipo() {
        return "Casa";
    }
}
