import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int num = sc.nextInt();
        int dup = num;

        // find no. of digits
        int count = 0;
        while (dup > 0) {
            dup = dup / 10;
            count++;
        }

        // main logic
        dup = num;
        int sum = 0;
        while (dup > 0) {
            int last = dup % 10;
            // sum += Math.pow(last, count);   Math.pow() returns double

            int power = 1;
            for(int i=1;i<=count;i++){
                power *= last;
            }

            sum += power;
            dup = dup / 10;
        }

        if (sum == num) {
            System.out.println("Yes " + num + " is armstrong.");
        } else {
            System.out.println("No " + num + " is not armstrong.");
        }

    }
}
