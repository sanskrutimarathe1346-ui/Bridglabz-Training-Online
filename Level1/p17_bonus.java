import java.util.Scanner;

public class p17_bonus {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter years of service=");
        int years=sc.nextInt();
        System.out.println("Enter salary=");
        int salary=sc.nextInt();

        if(years>5)
        {
            System.out.println("Bonus ="+salary*0.05);
        }
        else
        {
            System.out.println("No bonus");
        }

    }
}