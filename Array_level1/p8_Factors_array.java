import java.util.Scanner;

public class p8_Factors_array {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter No=");
        int no= sc.nextInt();
        int maxfactor=10;
        int index=0;

        int[] factors=new int[maxfactor];

        for(int i=1; i<=no; i++)
        {
            if(no%i==0)
            {
                if (index == maxfactor)
                {
                    maxfactor = maxfactor * 2;

                    int temp[] = new int[maxfactor];
                    for (int j = 0; j < factors.length; j++)
                    {
                        temp[j] = factors[j];
                    }
                    factors = temp;
                }
                factors[index] = i;
                index++;
            }

        }
        System.out.println("Factors of " + no + " are:");

        for (int i = 0; i < index; i++) {
            System.out.print(factors[i] + " ");
        }
    }
}