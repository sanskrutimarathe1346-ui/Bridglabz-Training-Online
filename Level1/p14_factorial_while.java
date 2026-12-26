import java.util.Scanner;

public class p14_factorial_while {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no=");
        int no=sc.nextInt();
        int fact=1;

        while(no>=1)
        {
            fact*=no;
            no--;
        }
        System.out.println("Factorial of  is "+fact);

    }
}