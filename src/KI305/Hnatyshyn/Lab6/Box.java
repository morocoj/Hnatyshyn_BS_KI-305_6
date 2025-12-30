package KI305.Hnatyshyn.Lab6;

/**
 * Клас Box реалізує сутність "Коробка", яку можна порівнювати за масою.
 */
public class Box implements Comparable<Box> {
    private int mass;
    private String content;

    public Box(String content, int mass) {
        this.content = content;
        this.mass = mass;
    }

    public int getMass() {
        return mass;
    }

    @Override
    public int compareTo(Box o) {
        return Integer.compare(this.mass, o.getMass());
    }

    @Override
    public String toString() {
        return "Коробка з: " + content + ", Маса: " + mass + "кг";
    }
}