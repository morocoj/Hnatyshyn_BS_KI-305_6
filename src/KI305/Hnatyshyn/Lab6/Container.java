package KI305.Hnatyshyn.Lab6;

/**
 * Клас Container реалізує сутність "Контейнер", яку можна порівнювати за масою.
 */
public class Container implements Comparable<Container> {
    private int mass;
    private String serialNumber;

    public Container(String serialNumber, int mass) {
        this.serialNumber = serialNumber;
        this.mass = mass;
    }

    public int getMass() {
        return mass;
    }

    @Override
    public int compareTo(Container o) {
        return Integer.compare(this.mass, o.getMass());
    }

    @Override
    public String toString() {
        return "Контейнер №" + serialNumber + ", Маса: " + mass + "кг";
    }
}