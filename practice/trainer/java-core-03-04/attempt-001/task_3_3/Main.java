import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] values = new int[n];
        for (int i = 0; i < values.length; i++) {
            values[i] = scanner.nextInt();
        }
        int target = scanner.nextInt();
        System.out.println("Index: " + indexOf(values, target));
    }

    static int indexOf(int[] values, int target) {
        // TODO
        return -1;
    }
}
