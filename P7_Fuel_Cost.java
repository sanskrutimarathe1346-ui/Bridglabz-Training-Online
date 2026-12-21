import java.util.Scanner;

public class P7_Fuel_Cost {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
         System.out.println("enter distance:");
        int dis=sc.nextInt();
         System.out.println("enter Mileage:");
        int mlg=sc.nextInt();
         System.out.println("enter Petrol Price:");
        int pp=sc.nextInt();
         System.out.println("enter no. of Friends:");
        int frnds=sc.nextInt();

        int fuel=(dis/mlg);
        System.out.println("Fuel Needed : "+fuel+"L");
        
        int total_price=(fuel*pp);
        System.out.println("Total Fuel Cost: Rs "+total_price);

        System.out.println("Share Per Head : Rs "+(total_price/frnds));
        sc.close();

    }
    
}
