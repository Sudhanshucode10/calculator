import java.util.Scanner;

public class simplecalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your number: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("Add"+ (a +b));
        System.out.println("Sub"+ (a -b));
        System.out.println("Multiple"+ (a *b));
        System.out.println("divide"+ (a /b));
            

    }
}
