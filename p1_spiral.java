import java.util.ArrayList;
import java.util.List;


public class p1_spiral {
    public static void main(String[] args) {

        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7,8,9}
        };
        int startrow=0;
        int endrow= matrix.length-1;
        int startcol=0;
        int endcol= matrix[0].length-1;
        int row,col=0;

        List<Integer> result=new ArrayList<>();

        while(startrow<=endrow && startcol<=endcol)
        {
            for(col=startcol ; col<=endcol ; col++)
            {
                result.add(matrix[startrow][col]);
            }
            startrow++;

            for(row=startrow ; row<=endrow ; row++)
            {
               result.add(matrix[row][endcol]);
            }
            endcol--;

            if(startrow<=endrow)
            {
                for(col=endcol ; col>=startcol ; col--)
                {
                    result.add(matrix[endrow][col]);
                }
                endrow--;

            }
            if(startcol<=endcol)
            {
                for(row=endrow ; row>=startrow ; row--)
                {
                    result.add(matrix[row][startcol]);
                }
                startcol++;
            }

        }
        System.out.println("Result="+result);

    }
}