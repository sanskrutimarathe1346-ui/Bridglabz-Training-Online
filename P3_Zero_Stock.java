import java.util.Scanner;

public class P3_Zero_Stock {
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

        int i=0;
        int j=arr.length-1;

        while(i<j)
        {
            if(arr[i]!=0 && arr[j]==0)
            {
                i++;
                j--;
            }
            else
            {
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
            }
        }
       
        System.out.println("Compacted Row: ");
         
        for(int k=0;k<n;k++)
        {
            System.out.print(arr[k]+" ");

        }
        sc.close();
    }
}
