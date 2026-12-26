import java.util.Scanner;

public class p1_divisibeBy5
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no.=");
        int no=sc.nextInt();

        if(no%5==0)
        {
            System.out.println("Is the number "+no+" divisible by 5? Yes");
        }
        else
        {
            System.out.println("Is the number "+no+" divisible by 5? No");
        }
        }
    }
