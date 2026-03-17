import java.util.Scanner;

public class PowerOfTwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        boolean isPower = false;

        while (num > 1) {
            if (num % 2 != 0) {
                isPower = false;
                break;
            }
            num = num / 2;
            isPower = true;
        }

        if (num == 1 && isPower) {
            System.out.println("Power of 2");
        } else {
            System.out.println("Not a Power of 2");
        }

        sc.close();
    }
}