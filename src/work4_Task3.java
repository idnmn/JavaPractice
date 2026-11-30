import java.util.Objects;

class ResonantCircuit {
    private double inductance;
    private double capacitance;
    private String name;

    public ResonantCircuit(String name, double inductance, double capacitance) {
        if (inductance <= 0 || capacitance <= 0) {
            throw new IllegalArgumentException("L и C должны быть больше 0");
        }
        this.name = name;
        this.inductance = inductance;
        this.capacitance = capacitance;
    }

    public double getInductance() { return inductance; }
    public double getCapacitance() { return capacitance; }
    public String getName() { return name; }

    public double getResonantFrequency() {
        return 1.0 / (2 * Math.PI * Math.sqrt(inductance * capacitance));
    }

    public String getDescription() {
        return String.format("%s: L=%.4f Гн, C=%.4f Ф, f_рез=%.2f Гц", name, inductance, capacitance, getResonantFrequency());
    }

    public String getImpedanceAtResonance() {
        return "Импеданс на резонансе: не определён";
    }

    @Override
    public String toString() {
        return "ResonantCircuit{" + "name='" + name + '\'' + ", L=" + inductance + ", C=" + capacitance + '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ResonantCircuit that = (ResonantCircuit) o;
        return Double.compare(that.inductance, inductance) == 0 &&
                Double.compare(that.capacitance, capacitance) == 0 &&
                Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, inductance, capacitance);
    }
}

class SeriesResonantCircuit extends ResonantCircuit {
    private double resistance;

    public SeriesResonantCircuit(String name, double inductance, double capacitance, double resistance) {
        super(name, inductance, capacitance);
        if (resistance <= 0) throw new IllegalArgumentException("R должно быть больше 0");
        this.resistance = resistance;
    }

    public double getResistance() { return resistance; }

    @Override
    public String getImpedanceAtResonance() {
        return String.format("Импеданс на резонансе: Z = R = %.2f Ом (минимальный)", resistance);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", R=" + resistance + " Ом [последовательный]";
    }

    @Override
    public String toString() {
        return super.toString().replace("ResonantCircuit", "SeriesResonantCircuit") +
                ", R=" + resistance;
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        SeriesResonantCircuit that = (SeriesResonantCircuit) o;
        return Double.compare(that.resistance, resistance) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), resistance);
    }
}

class ParallelResonantCircuit extends ResonantCircuit {
    private double qualityFactor;

    public ParallelResonantCircuit(String name, double inductance, double capacitance, double qualityFactor) {
        super(name, inductance, capacitance);
        if (qualityFactor <= 0) throw new IllegalArgumentException("Q должно быть больше 0");
        this.qualityFactor = qualityFactor;
    }

    public double getQualityFactor() { return qualityFactor; }

    @Override
    public String getImpedanceAtResonance() {
        double Z = qualityFactor * Math.sqrt(getInductance() / getCapacitance());
        return String.format("Импеданс на резонансе: Z = Q*sqrt(L/C) = %.2f Ом (максимальный)", Z);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", Q=" + qualityFactor + " [параллельный]";
    }

    @Override
    public String toString() {
        return super.toString().replace("ResonantCircuit", "ParallelResonantCircuit") +
                ", Q=" + qualityFactor;
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        ParallelResonantCircuit that = (ParallelResonantCircuit) o;
        return Double.compare(that.qualityFactor, qualityFactor) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), qualityFactor);
    }
}

public class work4_Task3 {
    public static void main(String[] args) {
        ResonantCircuit c1 = new SeriesResonantCircuit("Контур 1", 0.001, 0.0001, 10);
        ResonantCircuit c2 = new ParallelResonantCircuit("Контур 2", 0.001, 0.0001, 50);
        ResonantCircuit c3 = new SeriesResonantCircuit("Контур 3", 0.002, 0.00005, 15);

        ResonantCircuit[] circuits = {c1, c2, c3};

        System.out.println("=== Демонстрация полиморфизма ===");
        for (ResonantCircuit c : circuits) {
            System.out.println(c.getDescription());
            System.out.println(c.getImpedanceAtResonance());
            System.out.println(c);
            System.out.println("hashCode: " + c.hashCode());
            System.out.println("--------------------");
        }

        System.out.println("=== Проверка equals ===");
        ResonantCircuit c4 = new SeriesResonantCircuit("Контур 1", 0.001, 0.0001, 10);
        System.out.println("c1.equals(c4): " + c1.equals(c4));
        System.out.println("c1.equals(c2): " + c1.equals(c2));
    }
}