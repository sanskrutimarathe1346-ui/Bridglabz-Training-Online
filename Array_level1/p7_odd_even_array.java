import java.util.Scanner;

public class p7_odd_even_array {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter No=");
        int no= sc.nextInt();
        int size=(no / 2) + 1;

        int[] even=new int[size];
        int[] odd=new int[size];
        int evenindex=0;
        int oddindex=0;


        for(int i=1; i<=no; i++)
        {
            if(i%2==0)
            {
                even[evenindex]=i;
                evenindex++;
            }
            else
            {
                odd[oddindex]=i;
                oddindex++;
            }
        }
        System.out.println("Even array=");
        for(int i=0;i<evenindex;i++)
        {
            System.out.println(even[i]);
        }
        System.out.println("Odd array=");
        for(int i=0;i<oddindex;i++)
        {
            System.out.println(odd[i]);
        }



    }
}