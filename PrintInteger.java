import java.util.Scanner;

public class PrintInteger {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int number = sc.nextInt();

        System.out.println("You entered: " + number);

        sc.close();
    }
}