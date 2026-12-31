import java.util.Scanner;

public class p4_temp {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int cel=sc.nextInt();
        double fah=(cel*9/5)+32;
        System.out.println("The "+cel+" celcius is "+fah+" fahrenheit");
    }
}