import java.sql.SQLOutput;

public class p5_Best_Unbroken_Streak {
    public static void main(String[] args) {

        int nums[]={-2, 1, -3, 4, -1, 2, 1, -5};

        int  sum=0;

        int Maxsum=Integer.MIN_VALUE;

        for(int i:nums)
        {
            sum=sum+i;

            if(sum>Maxsum)
            {
                Maxsum=sum;
            }
            if(sum<0)
            {
                sum=0;
            }
        }
        System.out.println("Best Unbroken Streak Total: "+Maxsum);


    }
}