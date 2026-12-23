import java.util.Scanner;

public class P5_rotate_left {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int arr[]={10, 20, 30, 40, 50, 60};
        int n=arr.length;
        
            System.out.print("Enter k to move=");
            int k=sc.nextInt();

           int ans[]=new int[n];

           k=k%n;

           for(int i=0;i<n;i++)
           {
               ans[(i-k+n)%n]=arr[i];
           }
           System.out.println("Updated Shelf: ");

           for(int i=0;i<n;i++)
        {
            System.out.print(ans[i]+" ");

        }
        sc.close();



    }
}
