import java.util.Scanner;

public class p13_using_for {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no=");
        int no=sc.nextInt();
        int total=0;
        for(int i=1; i<=no; i++)
        {
            total+=i;
        }
        System.out.println("Using for loop sum is= "+total);
        System.out.println("The sum of "+no+"Natural numbers is "+(no * (no+1) / 2 ));
    }
}