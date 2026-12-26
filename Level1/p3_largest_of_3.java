import java.util.Scanner;

public class p3_largest_of_3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter nos.=");
        int no1=sc.nextInt();
        int no2=sc.nextInt();
        int no3=sc.nextInt();

        if(no1>no2 && no1>no3)
        {
            System.out.println("Largest is "+no1);
        }
        else if (no2>no1 && no2>no3)
        {
            System.out.println("Largest is "+no2);
        }
        else
        {
            System.out.println("Largest is "+no3);
        }

    }
}