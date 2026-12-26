import java.util.Scanner;

public class p13_multiples_while {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no.=");
        int no=sc.nextInt();
        int i=no-1;

        if(no<100)
        {
            while(i>=1)
            {
                if(no%i==0)
                {
                    System.out.println(i);
                }
                i--;

            }
        }
        else {
            System.out.println("Number not below 100");
        }
    }
}