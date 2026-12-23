import java.util.Scanner;
public class P4_Clock_Angle {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter hour");
        int hour=sc.nextInt();

        System.out.println("Enter minute");
        int min=sc.nextInt();

         double Hour_angle = (hour % 12) * 30 + min * 0.5;

         double minute_angle = min * 6;

         double angle=Math.abs(Hour_angle-minute_angle);

         if(angle>180)
         {
            angle=360-angle;
         }
         System.out.println("Smaller Hand Angle at "+hour+":"+min+"->"+angle+" degrees");

         sc.close();


    }
}
