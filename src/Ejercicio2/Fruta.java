package Ejercicio2;
import java.util.ArrayList;
import java.util.List;

public class Fruta implements Comparable<Fruta> {

    private String nombre;
    private double hectareas;
    private double costoProduccionPorTonelada;
    private double precioVentaPorTonelada;
    private List<PeriodoCosecha> periodos;

    public Fruta(String nombre, double hectareas, double costoProduccion, double precioVenta) {
        this.nombre = nombre;
        this.hectareas = hectareas;
        this.costoProduccionPorTonelada = costoProduccion;
        this.precioVentaPorTonelada = precioVenta;
        this.periodos = new ArrayList<>();
    }

    public void agregarPeriodo(PeriodoCosecha p) {
        periodos.add(p);
    }

    public void eliminarPeriodo(PeriodoCosecha p) {
        periodos.remove(p);
    }

    public double calcularCostoTotalPeriodo(PeriodoCosecha p) {
        return hectareas * p.getCantidadPorHectarea() * costoProduccionPorTonelada;
    }

    public double calcularGananciaPeriodo(PeriodoCosecha p) {
        double ingreso = hectareas * p.getCantidadPorHectarea() * precioVentaPorTonelada;
        double costo = calcularCostoTotalPeriodo(p);
        return ingreso - costo;
    }

    // equals -> frutas iguales si tienen mismo nombre
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Fruta f = (Fruta) obj;
        return nombre.equals(f.nombre);
    }
    public String getNombre(){
        return nombre;
    }

    @Override
    public int hashCode() {
        return nombre.hashCode();
    }

    @Override
    public int compareTo(Fruta otra) {
        return this.nombre.compareTo(otra.nombre);
    }
}

