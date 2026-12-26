import java.util.Scanner;

public class p4_checkprime {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no=");
        int no=sc.nextInt();
        boolean prime=true;

        for(int i=2; i<no; i++)
        {
            if(no%i==0)
            {
                prime=false;
                break;
            }
        }
        if(prime)
        {
            System.out.println("Is prime number");
        }
        else
        {
            System.out.println("Is not prime number");
        }
    }
}