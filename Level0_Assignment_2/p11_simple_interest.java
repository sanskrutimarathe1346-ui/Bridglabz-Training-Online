import java.util.Scanner;

public class p11_simple_interest {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int p=sc.nextInt();
        int r=sc.nextInt();
        int t=sc.nextInt();
        double SI=(p*r*t)/100;

        System.out.println("The Simple Interest is "+SI+"for Principal "+p+" Rate of Interest "+r+" and Time "+t);
    }
}