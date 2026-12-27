import java.util.Scanner;

public class p4_digit_temp_array {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number=");
        int no=sc.nextInt();
        int maxdigit=10;

        int[] digits=new int[maxdigit];
        int index=0;

        while(no!=0)
        {

            if(index==maxdigit)
            {
                maxdigit=maxdigit+10;
                int temp[] = new int[maxdigit];
                for (int j = 0; j < digits.length; j++)
                {
                    temp[j] = digits[j];
                }
                digits = temp;

            }
            int digit=no%10;

            digits[index]=digit;

            no=no/10;

            index++;
        }

        int largest=0;
        int s_largest=0;

        for(int i=0; i<index; i++)
        {
            if(digits[i]>largest)
            {
                s_largest=largest;
                largest=digits[i];
            }
            else if (digits[i]>s_largest && digits[i]<largest)
            {
                s_largest=digits[i];

            }
        }
        System.out.println("Largest digit: " + largest);
        System.out.println("Second Largest digit: " + s_largest);
    }
}