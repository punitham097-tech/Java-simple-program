import java.util.Scanner;

class SumAverage{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a : ");
        long a = sc.nextLong();
        System.out.print("Enter b : ");
        long b = sc.nextLong();

        long sum = a + b;
        double average = sum / 2.0;

        System.out.println("Sum = " + sum);

        
        System.out.println("Average = " + average);
    }
}