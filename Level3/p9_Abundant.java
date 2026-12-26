import java.util.Scanner;

public class p9_Abundant {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no=");
        int no=sc.nextInt();
        int no1=no;

        int sum=0;

        for(int i=1; i<no; i++)
        {
            if(no%i==0)
            {
                sum+=i;
            }
        }
        if(sum>no)
        {
            System.out.println("Abundant Number");
        }
        else
        {
            System.out.println("Not Abundant Number");
        }
    }
}