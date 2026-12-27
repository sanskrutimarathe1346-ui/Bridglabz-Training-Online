import java.util.Scanner;

public class p10_fizzbuzz {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter No=");
        int no= sc.nextInt();
        if(no<=0)
        {
            System.out.println("Please enter a positive integer.");
            return;
        }
        String[] result = new String[no + 1];
        for(int i=0; i<=no; i++)
        {
            if(i%3==0 && i%5==0)
            {
                result[i]="FizzBuzz";
            }
            else if(i%3==0)
            {
                result[i]="Fizz";
            }
            else if(i%5==0)
            {
                result[i]="Buzz";
            }
            else
            {
                result[i]=String.valueOf(i);
            }
        }
        for (int i = 0; i <= no; i++) {
            System.out.println("Position " + (i + 1) + " = " + result[i]);
        }
    }
}