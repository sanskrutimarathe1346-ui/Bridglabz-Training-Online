import java.util.Scanner;

public class p5_temp2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int fah=sc.nextInt();
        double cel=(fah-32)*5/9;
        System.out.println("The "+fah+" fahrenheit is "+cel+" celcius");
    }
}