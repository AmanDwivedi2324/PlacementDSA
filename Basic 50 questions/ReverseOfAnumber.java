
import java.util.*;
public class ReverseOfAnumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int num = sc.nextInt();
        int dup = num;
        int rev = 0;

        while(dup > 0){
            int last = dup % 10;
            rev = rev * 10 + last;
            dup /= 10;
        }

        System.out.println("Reverse of " + num + " is " + rev);
    }
}
