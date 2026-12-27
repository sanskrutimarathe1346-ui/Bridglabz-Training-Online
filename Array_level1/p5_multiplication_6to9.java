import java.util.Scanner;

public class p5_multiplication_6to9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] table = new int[4];
        System.out.println("Enter No=");
        int no = sc.nextInt();
        int k = 6;

        for (int i = 0; i < table.length; i++) {
            if (k <= 9) {
                table[i] = no*k;
                k++;
            }
        }
        for (int i = 0; i < table.length; i++) {
            System.out.println(no + " * " + (i + 6) + " = " + table[i]);
        }
    }
}

