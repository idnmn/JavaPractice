public class work4_Task1 {
    private double x1, y1, z1;
    private double x2, y2, z2;

    public work4_Task1(double x1, double y1, double z1, double x2, double y2, double z2) {
        this.x1 = x1; this.y1 = y1; this.z1 = z1;
        this.x2 = x2; this.y2 = y2; this.z2 = z2;
    }

    public double dx() { return x2 - x1; }
    public double dy() { return y2 - y1; }
    public double dz() { return z2 - z1; }

    public work4_Task1 add(work4_Task1 other) {
        double nx = this.x1;
        double ny = this.y1;
        double nz = this.z1;
        double ndx = this.dx() + other.dx();
        double ndy = this.dy() + other.dy();
        double ndz = this.dz() + other.dz();
        return new work4_Task1(nx, ny, nz, nx + ndx, ny + ndy, nz + ndz);
    }

    public double dotProduct(work4_Task1 other) {
        return this.dx() * other.dx() + this.dy() * other.dy() + this.dz() * other.dz();
    }

    public work4_Task1 multiply(double scalar) {
        double ndx = this.dx() * scalar;
        double ndy = this.dy() * scalar;
        double ndz = this.dz() * scalar;
        return new work4_Task1(x1, y1, z1, x1 + ndx, y1 + ndy, z1 + ndz);
    }

    public double length() {
        return Math.sqrt(dx() * dx() + dy() * dy() + dz() * dz());
    }

    public String toString() {
        return String.format("Вектор: (%.1f, %.1f, %.1f) -> (%.1f, %.1f, %.1f), составляющие: (%.1f, %.1f, %.1f)",
                x1, y1, z1, x2, y2, z2, dx(), dy(), dz());
    }

    public static void main(String[] args) {
        work4_Task1 v1 = new work4_Task1(1, 2, 3, 3, 3, 7);
        work4_Task1 v2 = new work4_Task1(0, 0, 0, 3, 2, 1);

        System.out.println("v1: " + v1);
        System.out.println("v2: " + v2);

        work4_Task1 sum = v1.add(v2);
        System.out.println("Сумма: " + sum);

        double dot = v1.dotProduct(v2);
        System.out.println("Скалярное произведение: " + dot);

        work4_Task1 scaled = v1.multiply(2);
        System.out.println("v1 * 2: " + scaled);

        System.out.println("Длина v1: " + v1.length());
    }
}