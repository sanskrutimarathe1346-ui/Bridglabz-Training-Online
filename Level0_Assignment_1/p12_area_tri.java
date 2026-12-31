import java.util.Scanner;

public class p12_area_tri {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int base= sc.nextInt();
        int ht= sc.nextInt();

        System.out.println("Area of triangle= "+0.5*base*ht);
    }
}