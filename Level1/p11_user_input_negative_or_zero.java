import java.util.Scanner;

public class p11_user_input_negative_or_zero {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter value=");
        int no=sc.nextInt();

                while(true)
                {
                    if(no==0 || no<0)
                    {
                        break;
                    }
                    else
                    {
                        System.out.println("Enter value=");
                         no=sc.nextInt();
                    }
                }
    }
}