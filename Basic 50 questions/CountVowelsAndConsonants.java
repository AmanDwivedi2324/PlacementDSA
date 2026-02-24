import java.util.Scanner;
public class CountVowelsAndConsonants {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the string : ");
        String str = sc.nextLine().toLowerCase();
        int vowels = 0;
        int consonants = 0;

        for(char ch:str.toCharArray()){
            if(Character.isLetter(ch)){
                if("aeiou".indexOf(ch) != -1){
                    vowels++;
                }
                else{
                    consonants++;
                }
            }
        }
        System.out.println("Number of Vowels are " + vowels);
        System.out.println("Number of consonants are " + consonants);

    }
}
