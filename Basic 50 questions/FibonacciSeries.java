import java.util.*;
public class FibonacciSeries {


    // 0 , 1 , 1 , 2 , 3 , 5 .....
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of terms : ");
        int num = sc.nextInt();

        if(num <= 0 ) return;
        
        int first = 0;
        int second = 1;

        if(num >= 1){
            System.out.print(first);
        }

        if(num >= 2){
            System.out.print(" , " + second);
        }
         
        for(int i=3;i<=num;i++){
            int latest = first + second;
            System.out.print(" , " + latest);
            first = second;
            second = latest;
        }
    }
}