import java.util.Scanner;

public class p9_uni_fee2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter fee=");
                int fee=sc.nextInt();
        System.out.println("Enter discount percent=");
                int discountPercent=sc.nextInt();

                double discout=fee*0.1;

                System.out.println("The discount amount is INR "+discout+" and final discounted fee is INR "+(fee-discout));
            }
        }
