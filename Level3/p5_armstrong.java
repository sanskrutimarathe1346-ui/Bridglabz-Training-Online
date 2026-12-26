import java.util.Scanner;

public class p5_armstrong {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter year=");
        int no=sc.nextInt();
        int sum=0;
        int no1=no;
        while(no!=0)
        {
            int digit=(no%10);
            sum=sum+(digit*digit*digit);
            no=no/10;
        }


            if(sum==no1)
            {
                System.out.println(no1+"->  armstrong no ");
            }
            else
            {
                System.out.println(no1+"->  Not Armstrong number  ");
            }



    }


}
