import java.util.Scanner;

public class P4_Mode_Selector {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter Season=");
        char season=sc.next().charAt(0);

         System.out.println("Enter  Room Temp=");
         int temp=sc.nextInt();

         if(season=='S')
         {
            System.out.println("Season: Summer");
            if(temp>28)
                System.out.println(" Mode: High Cool");
            else if(temp>=23 && temp<=28)
                System.out.println("Mode: Eco Cool");
            else
                System.out.println("Mode:Fan Only");
         }
         if(season=='W')
         {
            System.out.println("Season: Winter");
            if(temp<16)
                System.out.println(" Mode: High Heat'");
            else if(temp>=16 && temp<=22)
                System.out.println("Mode: Eco Heat");
            else
                System.out.println("Mode:Fan Only");
         }
         sc.close();
    }
}
