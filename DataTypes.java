import java.util.Scanner;

public class DataTypes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();   // jumlah test case
        sc.nextLine(); // buang newline

        for (int i = 0; i < T; i++) {
            String numStr = sc.nextLine();  // baca sebagai string
            try {
                long n = Long.parseLong(numStr);
                System.out.println(n + " can be fitted in:");
                if (n >= Byte.MIN_VALUE && n <= Byte.MAX_VALUE)
                    System.out.println("* byte");
                if (n >= Short.MIN_VALUE && n <= Short.MAX_VALUE)
                    System.out.println("* short");
                if (n >= Integer.MIN_VALUE && n <= Integer.MAX_VALUE)
                    System.out.println("* int");
                if (n >= Long.MIN_VALUE && n <= Long.MAX_VALUE)
                    System.out.println("* long");
            } catch (NumberFormatException e) {
                System.out.println(numStr + " can't be fitted anywhere.");
            }
        }
        sc.close();
    }
}
