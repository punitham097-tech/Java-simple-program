
import java.util.Scanner;

class Convert {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int num = sc.nextInt();

        float result = (float) num;

        System.out.println("Float value: " + result);
    }
}