import java.util.Scanner;

class LeapYear{
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a Year :");
        int Year = sc.nextInt();

        if (Year % 400 == 0){
            System.out.println("Leap Year");
        }
        else if (Year % 4 == 0){
            System.out.println("Leap Year");
        }
        else if (Year % 100 == 0){
            System.out.println("Not a Leap Year");
        }
        else{
            System.out.println("Not a Leap Year");
        }
    }
}