import java.util.Scanner;

public class P5_Three_Factor_Loan {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("enter credit score:");
        int crd=sc.nextInt();

        System.out.println("enter Annual Income :");
        int income=sc.nextInt();

        System.out.println("enter debt ratio :");
        int ratio=sc.nextInt();

        if(crd<600)
        {
            System.out.println("Rejected");
        }
        else if(crd<=749 && ratio<=35 && income>=400000)
        {
            System.out.println("'Approved (Standard 11.5%)");
        }
        else if( crd >= 750 && ratio <= 40 && income>=400000)
        {
            System.out.println(" Approved (Prime 9.0%) ");
        }
        else
        {
            System.out.println("Manual Review");
        }
        sc.close();


    }
}
