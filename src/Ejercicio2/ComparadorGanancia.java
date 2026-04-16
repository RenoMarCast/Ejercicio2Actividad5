package Ejercicio2;

import java.util.Comparator;

public class ComparadorGanancia implements Comparator<Fruta> {

    private PeriodoCosecha periodo;

    public ComparadorGanancia(PeriodoCosecha periodo) {
        this.periodo = periodo;
    }

    @Override
    public int compare(Fruta f1, Fruta f2) {
        double g1 = f1.calcularGananciaPeriodo(periodo);
        double g2 = f2.calcularGananciaPeriodo(periodo);
        return Double.compare(g1, g2);
    }
}
