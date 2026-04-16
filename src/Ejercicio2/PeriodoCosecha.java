package Ejercicio2;
public class PeriodoCosecha {
    private String nombrePeriodo;
    private double cantidadPorHectarea;

    public PeriodoCosecha(String nombrePeriodo, double cantidadPorHectarea) {
        this.nombrePeriodo = nombrePeriodo;
        this.cantidadPorHectarea = cantidadPorHectarea;
    }

    public String getNombrePeriodo() {
        return nombrePeriodo;
    }

    public double getCantidadPorHectarea() {
        return cantidadPorHectarea;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        PeriodoCosecha p = (PeriodoCosecha) obj;
        return nombrePeriodo.equals(p.nombrePeriodo);
    }

    @Override
    public int hashCode() {
        return nombrePeriodo.hashCode();
    }
}
