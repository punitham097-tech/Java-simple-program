
import java.util.Scanner;

class TimeConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter seconds: ");
        int sec = sc.nextInt();

        int hours = sec / 3600;
        int minutes = (sec % 3600) / 60;

        System.out.println("Hours: " + hours);
        System.out.println("Minutes: " + minutes);
    }
}