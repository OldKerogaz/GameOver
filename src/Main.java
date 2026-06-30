import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        GameCharacter bandit = new GameCharacter("Бандит", 100, 20);
        GameCharacter stalker = new GameCharacter("Сталкер", 120, 15);

        boolean game = true;

        while (game) {

            System.out.println();
            System.out.println("МЕНЮ ");
            System.out.println("1 - Бандит атакует Сталкера");
            System.out.println("2 - Сталкер атакует Бандита");
            System.out.println("3 - Лечить Бандита");
            System.out.println("4 - Лечить Сталкера");
            System.out.println("5 - Показать статус");
            System.out.println("6 - Выход");
            System.out.print("Выберите действие: ");

            int choice = scanner.nextInt();

            if (choice == 1) {

                bandit.attack(stalker);

            } else if (choice == 2) {

                stalker.attack(bandit);

            } else if (choice == 3) {

                System.out.print("На сколько лечить Бандита? ");
                int heal = scanner.nextInt();

                bandit.heal(heal);

            } else if (choice == 4) {

                System.out.print("На сколько лечить Сталкера? ");
                int heal = scanner.nextInt();

                stalker.heal(heal);

            } else if (choice == 5) {

                bandit.printStatus();
                stalker.printStatus();

            } else if (choice == 6) {

                game = false;

            } else {

                System.out.println("Нет такой команды!");

            }

        }

        scanner.close();
    }
}