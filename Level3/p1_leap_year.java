import java.util.Scanner;

public class p1_leap_year {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter year=");
        int year=sc.nextInt();

        if(year>=1582)
        {
            if(year%4==0)
            {
                if(year%100==0)
                {
                    if(year%400==0)
                    {
                        System.out.println("Leap year");
                    }
                    else
                    {
                        System.out.println("Not Leap year");
                    }
                }
                else
                {
                    System.out.println("Leap year");
                }
            }
            else
            {
                System.out.println("Not Leap year");
            }
        }
        else
        {
            System.out.println("Not valid year");
        }
    }
}