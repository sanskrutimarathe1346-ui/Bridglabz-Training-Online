import java.util.*;
public class P2_Multi_Zone_Distance {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
         double combined=0;

         System.out.println("Enter zone=");
         char zone=sc.next().charAt(0);

         System.out.println("Enter Weight= ");
         int wt=sc.nextInt();

         System.out.println("Material is hazardous= ");
         String hz = sc.next();

         System.out.println("Priority= ");
         String prt = sc.next();

         double zone_based=0;

         switch (zone) 
         {
            case 'N':
                zone_based=wt*12;
                break;
            case 'S':
                zone_based=wt*15;
                break;
            case 'E':
                zone_based=wt*18;
                break;
            case 'W':
                zone_based=wt*14;
                break;
         
            default:
                System.out.println("Enter valid zone");
                break;
        }
        System.out.println("Zone Base Charge :Rs."+zone_based);
        combined+=zone_based;

        if(wt>50)
        {
            System.out.println("Heavy Fee (10%): Rs."+(zone_based*0.10));
            combined+=(zone_based*0.10);
        }
        if(hz.equals("Yes") || hz.equals("yes"))
        {
            System.out.println("Hazard Escort Fee :Rs. 500");
            combined+=500;
        }
        if(prt.equals("Yes") || prt.equals("yes"))
        {
        System.out.println("Priority Total: Rs."+(combined*1.25));
        }
        sc.close();


    }


    
}
