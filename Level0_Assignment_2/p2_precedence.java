import java.util.Scanner;

public class p2_precedence {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();

        int res=a+b*c;
        System.out.println(" "+res);
         res=a * b + c;
        System.out.println(" "+res);
        res=c + a / b;
        System.out.println(" "+res);
        res= a % b + c;
        System.out.println(" "+res);
    }
}