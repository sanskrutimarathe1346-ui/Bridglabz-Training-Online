import java.util.Scanner;

public class P1_Arm_Strong {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("enter no. of array elements=");

        int n=sc.nextInt();
        int[] arr=new int[n];

        System.out.println("Enter array elements=");

        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();

        }

        for(int i=0;i<n;i++)
        {
            int no=arr[i];
            int no1=arr[i];
            int sum=0;
            while(no!=0)
            {
            int digit=(no%10);
            sum=sum+(digit*digit*digit);
            no=no/10;
            }

            if(sum==no1)
            {
                System.out.println(no1+"->  Special Match ");
            }
            else
            {
                System.out.println(no1+"->  Regular  ");
            }


        }
    }
    
    
}
