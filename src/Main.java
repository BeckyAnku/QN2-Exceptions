import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Main {
    static int mystery() {
        try {
            System.out.println("A");
            return 1;
        } catch (Exception e) {
            System.out.println("B");
            return 2;
        } finally {
            System.out.println("C");
            return 3;
        }
    }

    static int risky(int x) {
        try {
            if (x == 0) {
                throw new ArithmeticException();
            }

            int answer = 10 / x;
            return answer;
        } catch (ArithmeticException e) {
            System.out.println("caught");
            return -1;
        } finally {
            System.out.println("done");
        }
    }

    static void showFileLine() {
        try (BufferedReader reader = new BufferedReader(new FileReader("data.txt"))) {
            String text = reader.readLine();
            System.out.println(text);
        } catch (IOException e) {
            System.out.println("Could not read file.");
        }
    }

    public static void main(String[] args) {
        System.out.println("QUESTION 2 EXCEPTION WORK");
        System.out.println("-------------------------");

        int mysteryValue = mystery();
        System.out.println("Caller finally prints: " + mysteryValue);

        System.out.println();
        System.out.println("Call risky with zero");
        int zeroResult = risky(0);
        System.out.println("Return from risky(0): " + zeroResult);

        System.out.println();
        System.out.println("Call risky with two");
        int twoResult = risky(2);
        System.out.println("Return from risky(2): " + twoResult);

        System.out.println();
        SaccoAccount account = new SaccoAccount("David Okello", 120000);
        try {
            account.withdraw(80000);
            System.out.println("First withdrawal accepted.");
            account.withdraw(60000);
        } catch (InsufficientFundsException e) {
            System.out.println("Second withdrawal refused: " + e.getMessage());
        }
        System.out.println(account.getMemberName() + " balance: UGX " + account.getSavingsBalance());

        System.out.println();
        System.out.println("Try-with-resources result:");
        showFileLine();
    }
}
