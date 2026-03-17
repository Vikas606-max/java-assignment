import java.util.Scanner;

public class ReverseAddPalindrome {

    public static int reverse(int num) {
        int rev = 0;
        while (num != 0) {
            int digit = num % 10;
            rev = rev * 10 + digit;
            num = num / 10;
        }
        return rev;
    }

    public static boolean isPalindrome(int num) {
        return num == reverse(num);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int result = num;

        while (!isPalindrome(result)) {
            int rev = reverse(result);
            result = result + rev;
        }

        System.out.println("Palindrome = " + result);

        sc.close();
    }
}