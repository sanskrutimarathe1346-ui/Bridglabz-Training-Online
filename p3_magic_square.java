import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class p3_magic_square {
    public static void main(String[] args) {
        int[][] sqaure={{8,1,6},
                        {3,5,7},
                        {4,9,2}};


        int p_dig=0;
        int s_dig=0;
        boolean magic=true;
        List<Integer> list=new ArrayList<>();

        //row_wise sum

        for(int i=0; i<sqaure.length; i++)
        {
            int sum=0;
            for(int j=0; j<sqaure[0].length; j++)
            {
                sum+=sqaure[i][j];
            }
            list.add(sum);
        }

        //col_wise sum

        for(int i=0; i<sqaure[0].length; i++)
        {
            int sum=0;
            for(int j=0; j<sqaure.length; j++)
            {
                sum+=sqaure[j][i];
            }
            list.add(sum);
        }

        //p_diagonal
        for(int i=0; i<sqaure.length; i++)
        {

            for(int j=0; j<sqaure[0].length; j++)
            {
                if(i==j)
                {
                    p_dig+=sqaure[i][j];
                }
            }

        }
        list.add(p_dig);

        //s_diagonal
        for(int i=0; i<sqaure.length; i++)
        {
            s_dig+=sqaure[i][sqaure.length-1-i];
        }
        list.add(s_dig);

        for(int i=1; i<list.size();i++)
        {

            if(list.get(i)!=list.get(i-1))
            {
                System.out.println("Magic Square Check: InValid");
                magic=false;
                break;
            }

        }
        if(magic)
        {
            System.out.println("Magic Square Check: Valid");
            System.out.println("Target sum:"+list.get(0));
        }

    }
}