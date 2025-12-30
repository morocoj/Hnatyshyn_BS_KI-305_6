package KI305.Hnatyshyn.Lab6;

/**
 * Клас-драйвер для Лабораторної роботи №6.
 */
public class ShipHoldApp {
    public static void main(String[] args) {
        // 1. Створюємо трюм для Коробок (Box)
        System.out.println("--- Тестування трюму з коробками ---");
        ShipHold<Box> boxHold = new ShipHold<>();

        boxHold.addData(new Box("Яблуками", 50));
        boxHold.addData(new Box("Електронікою", 20));
        boxHold.addData(new Box("Книгами", 100)); // Найважчий

        Box maxBox = boxHold.findMax();
        System.out.println("\nНайважча коробка: " + maxBox);

        // Видаляємо один елемент
        boxHold.deleteData(1);
        System.out.println("Після видалення елементу з індексом 1:");
        boxHold.printAll();


        // 2. Створюємо трюм для Контейнерів (Container)
        System.out.println("\n--- Тестування трюму з контейнерами ---");
        ShipHold<Container> containerHold = new ShipHold<>();

        containerHold.addData(new Container("UA-101", 5000));
        containerHold.addData(new Container("US-202", 12000)); // Найважчий
        containerHold.addData(new Container("CN-303", 8000));

        Container maxContainer = containerHold.findMax();
        System.out.println("\nНайважчий контейнер: " + maxContainer);
    }
}