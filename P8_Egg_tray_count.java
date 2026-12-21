import java.util.Scanner;

public class P8_Egg_tray_count {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
        System.out.println("Enter Total eggs collected=-");
        int eggs=sc.nextInt();

        System.out.println("Total Eggs :"+eggs);

        System.out.println("Full Trays(12): "+ (eggs/12));

        System.out.println("Leftover Eggs: "+ (eggs%12));

        sc.close();

    }
    
}
