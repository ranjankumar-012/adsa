package Badlao;
import java.util.Scanner;

public class LCMandGCD {
    static int gcd(int a, int b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        System.out.print("Enter second number: ");
        int b = sc.nextInt();
        int gcdVal = gcd(a, b);
        int lcmVal = (a * b) / gcdVal;
        System.out.println("GCD of " + a + " and " + b + " is: " + gcdVal);
        System.out.println("LCM of " + a + " and " + b + " is: " + lcmVal);
    }
}
