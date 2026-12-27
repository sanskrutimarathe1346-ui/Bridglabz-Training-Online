import java.util.Scanner;

public class p10_digit_frequency {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number=");
        int no=sc.nextInt();
        int count=0;
        int no1=no;

        while(no!=0)
        {

            count++;
            no=no/10;
        }
        int[] digits=new int[count];
        int[] freq=new int[count];


        for(int i=0; i<digits.length; i++)
        {
            int digit=no1%10;
            digits[i]=digit;
            no1=no1/10;
        }
        for(int i=0; i<freq.length; i++)
        {
            freq[i]=1;

        }

        for(int i=0; i<digits.length; i++)

        {
            if(freq[i]==0)
            {
                continue;
            }
            for(int j=i+1; j<digits.length;j++)
            {
                if(digits[i]==digits[j])
                {
                    freq[i]=freq[i]+1;
                    freq[j]=0;

                }
            }

        }
        for(int i=0; i<digits.length; i++) {
            if (freq[i] != 0) {
                System.out.println("Frequency of " + digits[i] + " is =" + freq[i]);
            }
        }
    }
}