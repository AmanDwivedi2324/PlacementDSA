import java.util.*;

public class CheckPrimeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ente the number : ");
        int num = sc.nextInt();
        boolean flag = true;

        if(num <= 1){
            flag = false;
        }

        // brute force
        for(int i=2;i*i<=num;i++){
            if(num % i == 0){
                flag = false;
                break;
            }
        }
        if(flag){
            System.out.println("Yes " + num + " is prime.");
        }
        else{
            System.out.println("No " + num + " is not prime.");
        }
    }
}
