import java.util.Scanner;

public class p16_handshake {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int noOfStud= sc.nextInt();
        System.out.println("number of possible handshakes "+(noOfStud*(noOfStud-1))/2);
    }
}