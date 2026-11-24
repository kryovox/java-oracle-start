import java.util.Scanner;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int points = scanner.nextInt();
        scanner.nextLine();
        String command = scanner.nextLine().strip().toUpperCase(Locale.ROOT);
        // TODO: определите level и обработайте команду в switch.
    }
}
