import java.util.Scanner;

public class p6_pos_neg_zero {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no=");
        int no=sc.nextInt();

        if(no>0)
        {
            System.out.println("positive");
        }
        else if(no==0)
        {
            System.out.println("zero");
        }
        else
        {
            System.out.println("Negative");
        }
    }
}