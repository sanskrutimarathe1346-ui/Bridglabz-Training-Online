public class p2_rotated_matrix {
    public static void main(String[] args) {
        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7,8,9}
        };
        int n=matrix.length;
        int m= matrix[0].length;
        int[][] ans=new int[n][m];

        for(int i=0; i<n ;i++)
        {
            for(int j=0 ; j<m ; j++)
            {
                ans[j][i]=matrix[i][j];
            }
        }

        for(int i=0 ; i<n ; i++)
        {
            int start=0;
            int end=m-1;

            while(start<=end)
            {
                int temp=ans[i][start];
                ans[i][start]=ans[i][end];
                ans[i][end]=temp;

                start++;
                end--;

            }
        }

        System.out.println("Result =");
        for(int i=0 ; i<n ; i++)
        {
            System.out.println(" ");
            for(int j=0 ; j<m ; j++)
            {
                System.out.print(ans[i][j]+" ");
            }
        }
    }
}