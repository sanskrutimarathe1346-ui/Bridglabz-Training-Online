import java.util.Scanner;

public class P6_Bakery_Morning {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);

         System.out.println("Enter no. of Loaves=");
         int lv=sc.nextInt();

         System.out.println("Enter no. of Butter buns=");
         int bb=sc.nextInt();

         int total_amt=0;

        System.out.println("Bread Loaves (Rs.40 X"+lv+")=Rs."+(lv*40));

        System.out.println("Butter Buns (Rs.15 X"+bb+")=Rs."+(bb*15));

        System.out.println("Carry Bag Fee :Rs 5.00");

         total_amt=(lv*40)+(bb*15)+5;
        System.out.println("Total Payable =Rs."+total_amt);

        sc.close();



    }
}
