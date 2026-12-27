import java.util.Scanner;

public class p5_digit_reverse {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number=");
        int no=sc.nextInt();
        int count=0;
        int no1=no;

        while(no!=0)
        {

            count++;
            no=no/10;
        }
        int[] digits=new int[count];
        for(int i=0; i<digits.length; i++)
        {
            int digit=no1%10;
            digits[i]=digit;
            no1=no1/10;
        }
        for(int i=0 ;i<digits.length; i++)
        {
            System.out.println(" "+digits[i]);
        }
    }
}