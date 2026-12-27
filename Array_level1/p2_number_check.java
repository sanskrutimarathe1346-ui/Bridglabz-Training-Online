import java.util.Scanner;

public class p2_number_check {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        int[] num=new int[5];

        for(int i=0; i<num.length; i++)
        {
            System.out.println("Enter Number=");
            num[i]=sc.nextInt();
        }

        for(int i=0; i<num.length; i++)
        {
            if(num[i]>0)
            {
                if(num[i]%2==0)
                {
                    System.out.println(num[i]+" is Even");
                }
                else
                {
                    System.out.println(num[i]+" is Odd");
                }

            }
            else if(num[i]<0)
            {
                System.out.println(num[i]+" is negative");
            }
            else
            {
                System.out.println(num[i]+" value zero");
            }
        }



    }
}