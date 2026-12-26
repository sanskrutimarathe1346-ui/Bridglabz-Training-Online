import java.util.Scanner;

public class p8_counter {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no=");
        int no=sc.nextInt();

        while(no>=1)
        {
            System.out.println(no);
            no--;
        }
    }
}