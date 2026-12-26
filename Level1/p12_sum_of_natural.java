import java.util.Scanner;

public class p12_sum_of_natural {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no=");
        int no=sc.nextInt();
        int i=1;
        int total=0;
        while(i<=no)
        {
            total+=i;
            i++;
        }
        System.out.println("Using while sum is= "+total);
        System.out.println("The sum of "+no+"Natural numbers is "+(no * (no+1) / 2 ));
    }
}