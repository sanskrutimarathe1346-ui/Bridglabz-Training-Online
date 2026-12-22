public class P4_Diagonal_Sum {
    public static void main(String[] args) {
        int matrix[][] = {
            {10,20,30},
            {40,50,60},
            {70,80,90}
        };
        int p_digonal=0;
        int s_digonal=0;


        for(int i=0;i<matrix.length;i++)
        {
            for(int j=0;j<matrix[0].length;j++)
            {
                if(i==j)
                {
                    p_digonal=p_digonal+matrix[i][j];
                }
            }

        }
        for(int i=0;i<matrix.length;i++)
        {
            
                    s_digonal=s_digonal+matrix[i][matrix.length-1-i];
                    
                
            

        }


        System.out.println("Primary Diagonal  :"+p_digonal);
        System.out.println("Secondary Diagonal  :"+s_digonal);


    }
}
