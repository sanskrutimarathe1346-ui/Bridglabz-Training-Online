import java.util.Scanner;

public class p4_Triangle_Pascal_Rows {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter no. of rows=");
        int n=sc.nextInt();
        int[][] arr = new int[n][n];

        for(int i=0 ; i<n ; i++)
        {
            System.out.println();
            for(int j=0 ; j<=i ; j++)
            {
                if(j==0 || j==i)
                {
                    arr[i][j]=1;
                }
                else
                {
                    arr[i][j]=arr[i-1][j-1]+arr[i-1][j];

                }
            }
        }
        for(int i=0 ; i<n ; i++)
        {

            for(int j=0 ; j<=i ; j++)
            {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}