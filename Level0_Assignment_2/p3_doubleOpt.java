import java.util.Scanner;

public class p3_doubleOpt {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        double a=sc.nextInt();
        double b=sc.nextInt();
        double c=sc.nextInt();

        double res=a+b*c;
        System.out.println(" "+res);
        res=a * b + c;
        System.out.println(" "+res);
        res=c + a / b;
        System.out.println(" "+res);
        res= a % b + c;
        System.out.println(" "+res);
    }
}