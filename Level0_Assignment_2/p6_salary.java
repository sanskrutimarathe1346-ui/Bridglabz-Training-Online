import java.util.Scanner;

public class p6_salary {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int sal=sc.nextInt();
        int bns=sc.nextInt();
        System.out.println("The salary is INR "+sal+"  and bonus is INR "+bns+" Hence Total Income is INR "+(sal+bns));
    }
}