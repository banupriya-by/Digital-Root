import java.util.Scanner;

public class Main {

    public int digitalRootMethodOne(int number) {

        // o(1) Time complexity
        if (number == 0)
            return 0;

        if (number % 9 == 0)
            return 9;

        return (number % 9);
    }

    public int didgitalRootMethodTwo(int number) {
        String str = String.valueOf(number);
        int sum = 0;

        for (int i = 0; i < str.length(); i++) {   // o(n) Time complexity
            sum += number % 10;
            number /= 10;
        }
        return sum;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();

        Main m = new Main();

        // first method
        System.out.println(m.digitalRootMethodOne(number));

        // second method
        int root = m.didgitalRootMethodTwo(number);
        if (root < 10) {
            System.out.println(root);
        } else {
            System.out.println(m.didgitalRootMethodTwo(root));
        }

    }
}