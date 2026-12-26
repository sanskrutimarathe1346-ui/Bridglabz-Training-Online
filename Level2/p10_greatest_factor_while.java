import java.util.Scanner;

public class p10_greatest_factor_while {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no.=");
        int no=sc.nextInt();
        int great_factor=0;
        int i=no-1;


        while(i>=1)
        {
            if(no%i==0)
            {
                great_factor=i;
                break;
            }
            i--;
        }
        System.out.println("Greatest factor= "+great_factor);
    }
}