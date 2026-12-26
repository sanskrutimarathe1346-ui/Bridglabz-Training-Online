import java.util.Scanner;

public class p4_fizzbuzz {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no.=");
        int no=sc.nextInt();

        for(int i=1; i<no; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.println("FizzBuzz");

            } else if (i % 3 == 0) {
                System.out.println("Fizz");
            } else if (i % 5 == 0) {

                System.out.println("Buzz");
            }
            else
            {
                System.out.println(i);
            }
        }


    }
}