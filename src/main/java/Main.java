import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Race race = new Race();

        for (int i = 1; i <= 3; i++) {
            String name = "";
            while (true) {
                System.out.println("— Введите название машины №" + i + ":");
                name = scanner.nextLine().trim();
                if (!name.isEmpty()) {
                    break;
                }
                System.out.println("— Название не может быть пустым");
            }

            int speed = 0;
            while (true) {
                System.out.println("— Введите скорость машины №" + i + ":");
                String input = scanner.nextLine().trim();
                try {
                    speed = Integer.parseInt(input);
                    if (speed > 0 && speed <= 250) {
                        break;
                    } else {
                        System.out.println("— Неправильная скорость");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("— Неправильная скорость");
                }
            }

            Car car = new Car(name, speed);
            race.checkNewLeader(car);
        }

        System.out.println("Самая быстрая машина: " + race.leaderName);
        scanner.close();
    }
}