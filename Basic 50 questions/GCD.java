import java.util.Scanner;

public class GCD {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first digit : ");
        int first = sc.nextInt();
        System.out.print("Enter second digit : ");
        int second = sc.nextInt();

        if (first == 0) {
            System.out.println("GCD is " + second);
            return;
        }
        if (second == 0) {
            System.out.println("GCD is " + first);
            return;
        }

        // basic approach
        for (int i = Math.min(first, second); i >= 1; i--) {
            if (first % i == 0 && second % i == 0) {
                System.out.println("GCD of " + first + " and " + second + " is " + i);
                break;
            }
        }

        // euclidean approach

        int a = first;
        int b = second;

        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }

        System.out.println(a + " is gcd");
    }
}
