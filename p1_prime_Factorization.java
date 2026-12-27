public class p1_prime_Factorization {
    public static void main(String[] args) {

        int n=360;

        for(int d=2 ; d*d<=n ; d++)
        {
            while(n%d==0)
            {
                System.out.print(" "+d);
                n=n/d;
            }
        }

        if(n>1)
        {
            System.out.print(" "+n);
        }
    }
}