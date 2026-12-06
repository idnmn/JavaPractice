import java.util.*;

abstract class ResonantCircuit5 implements Comparable<ResonantCircuit5> {
    protected String name;
    protected double inductance;
    protected double capacitance;

    public ResonantCircuit5(String name, double inductance, double capacitance) {
        if (inductance <= 0 || capacitance <= 0) {
            throw new IllegalArgumentException("L и C должны быть больше 0");
        }
        this.name = name;
        this.inductance = inductance;
        this.capacitance = capacitance;
    }

    public double getResonantFrequency() {
        return 1.0 / (2 * Math.PI * Math.sqrt(inductance * capacitance));
    }

    public abstract String getType();
    public abstract String getImpedanceDescription();

    @Override
    public int compareTo(ResonantCircuit5 other) {
        return Double.compare(this.getResonantFrequency(), other.getResonantFrequency());
    }

    @Override
    public String toString() {
        return String.format("%s [%s]: L=%.4f Гн, C=%.4f Ф, f=%.2f Гц",
                name, getType(), inductance, capacitance, getResonantFrequency());
    }
}

class SeriesResonantCircuit5 extends ResonantCircuit5 {
    private double resistance;

    public SeriesResonantCircuit5(String name, double inductance, double capacitance, double resistance) {
        super(name, inductance, capacitance);
        if (resistance <= 0) throw new IllegalArgumentException("R должно быть больше 0");
        this.resistance = resistance;
    }

    @Override
    public String getType() { return "последовательный"; }

    @Override
    public String getImpedanceDescription() {
        return String.format("Z на резонансе = R = %.2f Ом (минимальный)", resistance);
    }

    @Override
    public String toString() {
        return super.toString() + ", R=" + resistance + " Ом";
    }
}

class ParallelResonantCircuit5 extends ResonantCircuit5 {
    private double qualityFactor;

    public ParallelResonantCircuit5(String name, double inductance, double capacitance, double qualityFactor) {
        super(name, inductance, capacitance);
        if (qualityFactor <= 0) throw new IllegalArgumentException("Q должно быть больше 0");
        this.qualityFactor = qualityFactor;
    }

    @Override
    public String getType() { return "параллельный"; }

    @Override
    public String getImpedanceDescription() {
        double Z = qualityFactor * Math.sqrt(inductance / capacitance);
        return String.format("Z на резонансе = Q*sqrt(L/C) = %.2f Ом (максимальный)", Z);
    }

    @Override
    public String toString() {
        return super.toString() + ", Q=" + qualityFactor;
    }
}

class CircuitCollection implements Iterable<ResonantCircuit5> {
    private List<ResonantCircuit5> circuits;

    public CircuitCollection() {
        this.circuits = new ArrayList<>();
    }

    public void add(ResonantCircuit5 c) { circuits.add(c); }

    public void sortByFrequency() {
        Collections.sort(circuits);
    }

    @Override
    public Iterator<ResonantCircuit5> iterator() {
        return circuits.iterator();
    }
}

public class work5 {
    public static void main(String[] args) {
        CircuitCollection collection = new CircuitCollection();

        collection.add(new SeriesResonantCircuit5("Контур A", 0.001, 0.0001, 10));
        collection.add(new ParallelResonantCircuit5("Контур B", 0.003, 0.00005, 50));
        collection.add(new SeriesResonantCircuit5("Контур C", 0.001, 0.0002, 5));
        collection.add(new ParallelResonantCircuit5("Контур D", 0.005, 0.0001, 30));

        System.out.println("=== До сортировки ===");
        for (ResonantCircuit5 c : collection) {
            System.out.println(c);
            System.out.println("  " + c.getImpedanceDescription());
        }

        collection.sortByFrequency();

        System.out.println("\n=== После сортировки по частоте (Comparable) ===");
        for (ResonantCircuit5 c : collection) {
            System.out.println(c);
        }

        System.out.println("\n=== Обработка через общий тип (массив) ===");
        ResonantCircuit5[] array = {
                new SeriesResonantCircuit5("X", 0.001, 0.0001, 10),
                new ParallelResonantCircuit5("Y", 0.002, 0.00005, 50)
        };
        for (ResonantCircuit5 c : array) {
            System.out.println(c.getType() + ": " + c.getImpedanceDescription());
        }

        System.out.println("\n=== Объяснение ===");
        System.out.println("Абстрактный класс ResonantCircuit5 задаёт общий контракт: частота, тип, импеданс.");
        System.out.println("Comparable позволяет сортировать контуры по резонансной частоте через Collections.sort().");
        System.out.println("Iterable позволяет обходить собственную коллекцию CircuitCollection через for-each.");
    }
}