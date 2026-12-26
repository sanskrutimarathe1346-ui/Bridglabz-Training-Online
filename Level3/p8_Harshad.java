import java.util.Scanner;

public class p8_Harshad {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no=");
        int no=sc.nextInt();
        int no1=no;

        int sum=0;
        while(no!=0)
        {
            int digit=(no%10);
            sum+=digit;
            no=no/10;
        }
        if(no1%sum==0)
        {
            System.out.println("Harshad no");
        }
        else
        {
            System.out.println("Not Harshad no");
        }

    }
}