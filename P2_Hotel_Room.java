import java.util.Scanner;

public class P2_Hotel_Room {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int grand_total=0;

        System.out.println("Enter Room Type=");
        char room=sc.next().charAt(0);

         System.out.println("Enter number of nights=");
         int nights=sc.nextInt();

         System.out.println("Is it peak season= ");
         String peak = sc.next();

         System.out.println("Is is Weekend= ");
         String weekend = sc.next();

         System.out.println("Want breakfast= ");
         String break_fast = sc.next();

         switch (room) {
            case 'S':
                grand_total+=2500;
                break;
            case 'D':
                grand_total+=4000;
                break;
            case 'U':
                grand_total+=7000;
                break;
            
            
            default:
                System.out.println("Invalid input");
                break;
         }

         if(peak.equals("Yes") || peak.equals("yes"))
         {
            grand_total+=(grand_total*0.25);
         }
         if(weekend.equals("Yes") || weekend.equals("yes"))
         {
            grand_total+=500;
         }
         if(break_fast.equals("Yes") || break_fast.equals("yes"))
         {
            grand_total+=350;
         }

         System.out.println("Nightly Rate : Rs."+grand_total);

         System.out.println("3-Night Total: Rs."+(grand_total*nights));

         sc.close();



    }
}
