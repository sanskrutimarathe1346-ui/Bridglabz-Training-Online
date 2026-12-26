import java.util.Scanner;

public class p9_greatest_factor {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no.=");
        int no=sc.nextInt();
        int great_factor=0;

        for(int i=no-1; i>=1; i--)
        {
            if(no%i==0)
            {
                great_factor=i;
                break;
            }
        }
        System.out.println("Greatest factor= "+great_factor);
    }
}