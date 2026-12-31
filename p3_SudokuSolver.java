public class p3_SudokuSolver {
    static int[][] grid= {
            {0, 0, 2, 4},
            {2, 4, 0, 0},
            {0, 0, 4, 2},
            {4, 2, 0, 0}
    };
     static boolean safe(int row,int col,int num)
     {
         for(int i=0; i<4; i++)
         {
             if(grid[row][i]==num)
             {
                 return false;
             }
             if(grid[i][col]==num)
             {
                 return false;
             }
         }
         int startrow=(row/2)*2;
         int startcol=(col/2)*2;

         for(int i=startrow; i< startrow+2; i++)
         {
             for(int j=startcol; j<startcol+2; j++)
             {
                 if(grid[i][j]==num)
                 {
                     return false;
                 }
             }
         }
         return  true;
     }

     static  boolean solve()
     {
         for(int i=0; i<4; i++)
         {
             for(int j=0; j<4; j++)
             {
                 if(grid[i][j]==0)
                 {
                     for(int num=1; num<=4; num++)
                     {
                         if(safe(i,j,num))
                         {
                             grid[i][j]=num;

                             if(solve())
                             {
                                 return  true;
                             }
                             grid[i][j]=0;
                         }
                     }
                     return false;
                 }
             }
         }
         return true;
     }
    public static void main(String[] args) {
         if(solve())
         {
             for (int i = 0; i < 4; i++)
             {
                 for (int j = 0; j < 4; j++)
                 {
                     System.out.print(grid[i][j]+" ");
                 }
                 System.out.println();
             }
         }
         else
         {
             System.out.println("No solution");
         }

    }
}