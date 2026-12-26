import java.util.Scanner;

public class p18_multi_table {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no=");
        int no=sc.nextInt();

        for(int i=6; i<=9; i++)
        {
            System.out.println(no+"*"+i+"="+(no*i));
        }
    }
}