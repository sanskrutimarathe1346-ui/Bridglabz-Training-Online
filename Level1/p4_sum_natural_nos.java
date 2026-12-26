import java.util.Scanner;

public class p4_sum_natural_nos {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no.=");
        int no=sc.nextInt();

        if(no>0)
        {
            System.out.println("The sum of "+no+"Natural numbers is "+(no * (no+1) / 2 ));
        }
        else
        {
            System.out.println("The number "+no+" is not a natural number");
        }
    }
}