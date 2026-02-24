import java.util.*;
public class CheckPalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int num = sc.nextInt();

        if(num < 0){
            System.out.println("Negative numbers are not palindrome.");
        }

        int dup = num;
        int rev = 0;

        while(dup > 0){
            int last = dup % 10;
            rev = rev * 10 + last;
            dup = dup/10;
        }

        if(rev == num){
            System.out.println("Yes " + num + " is palindrome.");
        }
        else{
            System.out.println("No " + num + " is not palindrome.");
        }
    }
}
