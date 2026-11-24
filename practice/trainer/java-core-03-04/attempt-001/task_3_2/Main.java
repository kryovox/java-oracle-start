import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] values = new int[n];
        for (int i = 0; i < values.length; i++) {
            values[i] = scanner.nextInt();
        }
        System.out.println("Min: " + min(values));
        System.out.println("Even: " + countEven(values));
    }

    static int min(int[] values) {
        // TODO
        return 0;
    }

    static int countEven(int[] values) {
        // TODO
        return 0;
    }
}
