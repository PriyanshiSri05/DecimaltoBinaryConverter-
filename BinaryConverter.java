import java.util.Scanner;

public class BinaryConverter {

    // Convert Decimal to Binary
    public static String decimalToBinary(int n) {
        return Integer.toBinaryString(n);
    }

    // Convert Binary to Decimal
    public static int binaryToDecimal(String b) {
        return Integer.parseInt(b, 2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Binary Converter");
        System.out.println("1. Decimal to Binary");
        System.out.println("2. Binary to Decimal");

        System.out.print("Enter choice (1 or 2): ");
        int choice = sc.nextInt();

        if (choice == 1) {
            System.out.print("Enter decimal number: ");
            int num = sc.nextInt();
            System.out.println("Binary: " + decimalToBinary(num));
        } else if (choice == 2) {
            System.out.print("Enter binary number: ");
            String bin = sc.next();
            System.out.println("Decimal: " + binaryToDecimal(bin));
        } else {
            System.out.println("Invalid choice");
        }

        sc.close();
    }
}
