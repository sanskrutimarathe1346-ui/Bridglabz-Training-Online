import java.util.Scanner;

public class p9_counter_for {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no=");
        int no=sc.nextInt();

        for(int i=no; i>=1 ; i--)
        {
            System.out.println(" "+i);
        }
    }
}