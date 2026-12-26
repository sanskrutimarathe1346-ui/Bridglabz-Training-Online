import java.util.Scanner;

public class p11_multiples {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no.=");
        int no=sc.nextInt();

        if(no<100)
        {
            for(int i=100; i>=1; i--)
            {
                if(no%i==0)
                {
                    System.out.println(i);
                }

            }
        }
        else {
            System.out.println("Number not below 100");
        }
    }
}