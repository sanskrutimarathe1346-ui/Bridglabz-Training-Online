import java.util.Scanner;

public class p6_count_digit {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no=");
        int no=sc.nextInt();
        int count=0;
        while(no!=0)
        {
            int digit=(no%10);
           count++;
            no=no/10;
        }
        System.out.println("No of digits="+count);
    }
}