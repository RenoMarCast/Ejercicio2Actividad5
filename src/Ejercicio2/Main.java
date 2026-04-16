package Ejercicio2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Fruta manzana = new Fruta("Manzana", 10, 500, 800);
        Fruta pera = new Fruta("Pera", 8, 400, 700);

        PeriodoCosecha verano = new PeriodoCosecha("Verano", 2.5);

        manzana.agregarPeriodo(verano);
        pera.agregarPeriodo(verano);

        System.out.println("Ganancia manzana: " + manzana.calcularGananciaPeriodo(verano));
        System.out.println("Ganancia pera: " + pera.calcularGananciaPeriodo(verano));

        List<Fruta> lista = new ArrayList<>();
        lista.add(manzana);
        lista.add(pera);

        Collections.sort(lista, new ComparadorGanancia(verano));

        System.out.println("Ordenadas por ganancia:");
        for (Fruta f : lista) {
            System.out.println(f.getNombre());
        }
    }
}
