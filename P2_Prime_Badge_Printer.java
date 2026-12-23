import java.util.ArrayList;
import java.util.Scanner;

public class P2_Prime_Badge_Printer {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter start of range=");
        int start=sc.nextInt();

        System.out.println("Enter end of range=");
        int end=sc.nextInt();
        ArrayList<Integer> list=new ArrayList<>();
        int count=0;
        

        while(start <= end)
        {
            boolean prime=true;
             for(int j=2; j<start ;j++)
             {
                if(start%j==0)
                {
                  
                    prime=false;
                    break;
                     
                }
             }

                if(prime==true)
                {
                    list.add(start);
                    count++;
                }
                start++;
        }
        
            System.out.println("Primes=("+start+"-"+end+")="+list);
             System.out.println("Count="+count);
             sc.close();

    }
    
}
