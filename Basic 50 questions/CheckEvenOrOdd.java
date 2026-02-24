import java.util.*;

class CheckEvenOrOdd{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int num = sc.nextInt();

        if(num % 2 == 0){
            System.out.println("Yes " + num + " is even.");
        }
        else{
            System.out.println("No " + num + " is not even.");
        }
    }
}