import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Добро пожаловать в мини-ежедневник!");
        ArrayList<String> notes = new ArrayList<>();
        boolean running = true;

        while (running) {
            int choice = chooseUssage(scanner);

            if (choice == 1) {
                System.out.println("Введите текст заметки: ");
                scanner.nextLine(); // убираем оставшийся Enter
                String note = scanner.nextLine();
                notes.add(note);
                System.out.println("Заметка добавлена!");
            } else if (choice == 2) {
                if (notes.isEmpty()) {
                    System.out.println("Заметок пока нет.");
                } else {
                    System.out.println("Ваши заметки:");
                    for (String note : notes) {
                        System.out.println("- " + note);
                    }
                }
            } else if (choice == 3) {
                System.out.println("Выход...");
                running = false; // остановка цикла
            } else {
                System.out.println("Некорректный ввод. Попробуйте снова.");

            }


        }
        scanner.close();

}
    private static int chooseUssage (Scanner scanner){

        System.out.println("\nМеню:");
        System.out.println("1. Добавить заметку");
        System.out.println("2. Показать все заметки");
        System.out.println("3. Выйти");
        System.out.print("Введите 1, 2 или 3: ");

        int choice = scanner.nextInt();
        return choice;
    }
}

