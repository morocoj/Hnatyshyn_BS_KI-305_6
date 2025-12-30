package KI305.Hnatyshyn.Lab6;

import java.util.ArrayList;

/**
 * Параметризований клас ShipHold реалізує трюм для зберігання вантажу.
 * @param <T> Тип вантажу, який має реалізовувати інтерфейс Comparable (для порівняння).
 */
public class ShipHold<T extends Comparable<T>> {
    private ArrayList<T> cargoList;

    /**
     * Конструктор
     */
    public ShipHold() {
        cargoList = new ArrayList<>();
    }

    /**
     * Знаходить максимальний елемент у трюмі (найважчий вантаж).
     * @return Максимальний елемент або null, якщо трюм порожній.
     */
    public T findMax() {
        if (cargoList.isEmpty()) {
            return null;
        }

        T max = cargoList.get(0);
        for (int i = 1; i < cargoList.size(); i++) {
            if (cargoList.get(i).compareTo(max) > 0) {
                max = cargoList.get(i);
            }
        }
        return max;
    }

    /**
     * Додає новий вантаж у трюм.
     * @param data Елемент для додавання.
     */
    public void addData(T data) {
        cargoList.add(data);
        System.out.println("Елемент додано: " + data);
    }

    /**
     * Видаляє вантаж з трюму за індексом.
     * @param i Індекс елемента для видалення.
     */
    public void deleteData(int i) {
        if (i >= 0 && i < cargoList.size()) {
            cargoList.remove(i);
            System.out.println("Елемент за індексом " + i + " було видалено.");
        } else {
            System.out.println("Помилка: Індекс " + i + " виходить за межі масиву.");
        }
    }

    /**
     * Виводить весь вміст трюму (для сумісності з попереднім кодом).
     */
    public void printAll() {
        if (cargoList.isEmpty()) {
            System.out.println("Трюм порожній.");
            return;
        }
        for (T item : cargoList) {
            System.out.println(item);
        }
    }

    /**
     * Повертає рядкове представлення вмісту трюму.
     */
    @Override
    public String toString() {
        return "Вміст трюму: " + cargoList.toString();
    }
}