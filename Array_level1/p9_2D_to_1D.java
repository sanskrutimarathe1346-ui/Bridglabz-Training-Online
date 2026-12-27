import java.util.Scanner;

public class p9_2D_to_1D {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter rows=");
        int row=sc.nextInt();
        System.out.println("Enter columns=");
        int col=sc.nextInt();
        int[][] matrix=new int[row][col];
        int[] arr=new int[row*col];
        int k=0;

        for(int i=0;i<row;i++)
        {
            for(int j=0;j<col;j++)
            {
                System.out.println("Enter values=");
                matrix[i][j]= sc.nextInt();
            }
        }

        for(int i=0;i<row;i++)
        {

            for(int j=0;j<col;j++)
            {
                System.out.print(" "+matrix[i][j]);
            }
            System.out.println();
        }


        for(int i=0;i<row;i++)
        {
            for(int j=0;j<col;j++)
            {
                int no=matrix[i][j];
                arr[k]=no;
                k++;
            }
        }
        System.out.println("Array elements=");

        for(int i=0;i<arr.length;i++)
        {
            System.out.print(" "+arr[i]);
        }


    }
}