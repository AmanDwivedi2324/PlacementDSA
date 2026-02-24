import java.util.Scanner;
public class SumOfDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the digit : ");
        int num = sc.nextInt();
        int sum = 0;
        int dup = num;

        while(dup > 0){
            int last = dup % 10;
            sum += last;
            dup = dup/10;
        }
        System.out.println("The sum of digits of " + num + " is " + sum);
    }
}
