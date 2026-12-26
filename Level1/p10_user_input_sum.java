import java.util.Scanner;

public class p10_user_input_sum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        double total=0.0;

        System.out.println("Enter value=");
        double no=sc.nextInt();

        while(no!=0)
        {
            total+=no;
            System.out.println("Enter value=");
            no=sc.nextInt();
        }
        System.out.println("Total= "+total);
    }
}