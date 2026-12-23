import java.util.Scanner;

public class P3_Next_Day_Date {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter Day=");
        int day=sc.nextInt();

        System.out.println("Enter Month=");
        int month=sc.nextInt();

        System.out.println("Enter year=");
        int year=sc.nextInt();

        int days=0;

        if(month==4 || month==6 || month==9 || month==11)
        {
            days=30;
        }
        else if(month==2)
        {
            if((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0))
            {
                days=29;
            }
            else
            {
                days=28;

            }
        }
        else
        {
            days=31;
        }


        if(day<days)
        {
            day++;
        }
        else
        {
            day=1;

            if(month==12)
            {
                month=1;
                year++;

            }
            else
            {
                month++;
            }
            
        }
        System.out.println("Next Date will be: "+day+"-"+month+"-"+year);
        sc.close();

    }
    
}
