import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Lists list = new Lists();
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n1. Добавить в конец");
            System.out.println("2. Добавить за индексом");
            System.out.println("3. Удалить");
            System.out.println("4. Получить элемент");
            System.out.println("5. Размер");
            System.out.println("6. Вместимость");
            System.out.println("7. Вывести лист");
            System.out.println("0. Выход");

            int choice = readInt(sc);

            switch (choice) {

                case 1:
                    System.out.print("Число: ");
                    list.add(readInt(sc));
                    break;

                case 2:
                    System.out.print("Индекс: ");
                    int index = readInt(sc);

                    System.out.print("Число: ");
                    int value = readInt(sc);

                    list.add(index, value);
                    break;

                case 3:
                    System.out.print("Индекс: ");
                    list.remove(readInt(sc));
                    break;

                case 4:
                    System.out.print("Индекс: ");
                    System.out.println(list.get(readInt(sc)));
                    break;

                case 5:
                    System.out.println("Size: " + list.size());
                    break;

                case 6:
                    System.out.println("Capacity: " + list.capacity());
                    break;

                case 7:
                    list.print();
                    break;

                case 0:
                    return;

                default:
                    System.out.println("Неверный пункт меню");
            }
        }
    }

    public static int readInt(Scanner sc) {
        while (true) {
            String input = sc.nextLine();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.print("Введите число, не текст: ");
            }
        }
    }
}