import java.util.Scanner;
public class calculator {
    public static void main(String[]args) {
        System.out.println("My name is Ankit");
        Scanner input= new Scanner(System.in);
        
        System.out.println("Enter your p value: ");
        int P = input.nextInt();
        
        System.out.println("Enter your t value: ");
        int T = input.nextInt();

        int addition = (P+T);
        System.out.println("your answer is: "+addition);
    }
}