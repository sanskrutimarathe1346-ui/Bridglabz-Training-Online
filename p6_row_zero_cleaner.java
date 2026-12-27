public class p6_row_zero_cleaner {
    public static void main(String[] args) {
        int[][] matrix = {
                {1,1,1},
                {1, 0, 1},
                {1, 1, 1}
        };

        int zero_row=0,zero_col=0;

        for(int i=0 ; i<matrix.length ;i++)
        {
            for(int j=0 ; j<matrix[0].length ;j++)
            {
                if(matrix[i][j]==0)
                {
                    zero_row=i;
                    zero_col=j;
                }
            }
        }
        for(int i=0 ; i<matrix.length ;i++)
        {
            System.out.println();
            for(int j=0 ; j<matrix[0].length ;j++)
            {
                if(i==zero_row || j==zero_col)
                {
                    matrix[i][j]=0;
                }
                System.out.print(matrix[i][j]+" ");
            }
        }


    }
}