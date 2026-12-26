import java.util.Scanner;

public class p15_factorial_for {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no=");
        int no=sc.nextInt();
        int fact=1;

        for(int i=1; i<=no; i++)
        {
            fact*=i;
        }
        System.out.println("Factorial of "+no+" is "+fact);
    }
}