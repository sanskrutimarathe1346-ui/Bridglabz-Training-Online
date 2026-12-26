import java.util.Scanner;

public class p8_factors_while
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no.=");
        int no=sc.nextInt();
        int i=1;
        while(i<=no)
        {
            if(no%i==0)
            {
                System.out.println(i);
            }
            i++;
        }
    }
}