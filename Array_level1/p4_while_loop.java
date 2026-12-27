import java.util.Scanner;

public class p4_while_loop {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] num=new int[10];
        int i=0;
        double total=0.0;

        while(true)
        {
            System.out.println("Enter No=");
            num[i]= sc.nextInt();

            if(num[i]==0 || num[i]<0 ||i==9)
            {
                break;
            }
            else
            {
               total+=num[i];
                i++;
            }
        }
        System.out.println("Array elements=");

        for(int k=0;k<num.length;k++)
        {
            System.out.println(num[k]);
        }
        System.out.println("total= "+total);
    }
}