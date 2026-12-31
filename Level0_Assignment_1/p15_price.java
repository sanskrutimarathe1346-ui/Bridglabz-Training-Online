import java.util.Scanner;

public class p15_price {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int price= sc.nextInt();
        int qt= sc.nextInt();
        System.out.println("The total purchase price is INR "+(price*qt)+"  if the quantity "+qt+" and unit price is INR "+price);
    }
}