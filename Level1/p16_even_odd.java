import java.util.Scanner;

public class p16_even_odd {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no=");
        int no=sc.nextInt();

        for(int i=1 ; i<=no; i++)
        {
            if(i%2==0)
            {
                System.out.println(i+" is even");
            }
            else
            {
                System.out.println(i+" is odd");
            }
        }
    }
}