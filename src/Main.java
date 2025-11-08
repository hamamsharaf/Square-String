import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < t; i++) {
            String s = scanner.nextLine();

            if (s.length() % 2 == 1) {
                System.out.println("NO");
            } else {
                int n = s.length() / 2;
                System.out.println(s.substring(0, n).equals(s.substring(n)) ? "YES" : "NO");
            }
        }

        scanner.close();
    }
}