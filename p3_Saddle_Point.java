import java.util.ArrayList;
import java.util.List;

public class p3_Saddle_Point {
    public static void main(String[] args) {
        int[][] matrix = {
                {3, 7, 8},
                {9, 11, 13},
                {15, 16, 17}
        };

        int n = matrix.length;
        int m = matrix[0].length;
        int min, max = 0;

        for(int i=0 ; i<n ; i++)
        {
            min=matrix[i][0];
            int col=0;
            for(int j=1 ;j<n ;j++)
            {
                if(matrix[i][j]<min)
                {
                    min=matrix[i][j];
                    col=j;
                }
            }
            boolean isMax=true;

            for(int k=0 ; k<n ; k++)
            {
                if(matrix[k][col]>min)
                {
                    isMax=false;
                    break;
                }
            }

            if(isMax)
            {
                System.out.println("Saddle Point: "+min);
                System.out.println("Position row "+(i+1)+" ,Column "+(col+1));
            }

        }

    }
}
