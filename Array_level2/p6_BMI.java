import java.util.Scanner;

public class p6_BMI {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no. of person=");
        int p=sc.nextInt();

        double[] height=new double[p];
        double[] weight=new double[p];
        double[] BMI=new double[p];

        for(int i=0;i<p;i++)
        {
            System.out.println("Enter height=");
            height[i]=sc.nextInt();
            System.out.println("Enter weight=");
            weight[i]=sc.nextInt();

            BMI[i]=(weight[i]/(height[i]*height[i]));

        }
        for(int i=0;i<p;i++)
        {
            System.out.println("for person "+(i+1));
            System.out.println("Weight="+weight[i]);
            System.out.println("Height="+height[i]);
            System.out.println("BMI="+BMI[i]);

            if(BMI[i]<=18.4)
            {
                System.out.println("Status=Underweight");
            }
            else if(BMI[i]>=18.5 && BMI[i]<=24.9)
            {
                System.out.println("Status=Normal");
            }
            else if(BMI[i]>=25.0 && BMI[i]<=39.9)
            {
                System.out.println("Status=Overweight");
            }
            else
            {
                System.out.println("Status=Obese");
            }
        }


    }
}