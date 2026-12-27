import java.util.Scanner;

public class p2_young_small {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        int[] age=new int[3];
        int[] height=new int[3];

        for(int i=0; i<3; i++)
        {
            System.out.println("Enter age=");
            age[i]=sc.nextInt();
            System.out.println("Enter height=");
            height[i]=sc.nextInt();

        }
        int min=age[0];
        for(int i=1; i<3; i++)
        {
            if(age[i]<min)
            {
                min=age[i];
            }
        }
        int max=height[0];
        for(int i=1; i<3; i++)
        {
            if(height[i]>max)
            {
                max=height[i];
            }
        }

        System.out.println("Youngest is with age= "+min);
        System.out.println("Tallest is with height= "+max);




    }
}