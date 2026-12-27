import java.util.Scanner;

public class p7_BMI_2d {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no. of person=");
        int p=sc.nextInt();

        double[][] persondata=new double[p][3];
        String[] weightStatus = new String[p];


        for(int i=0; i<p; i++)
        {
            double weight,height;

            System.out.println("Enter height=");
            height=sc.nextDouble();
            System.out.println("Enter weight=");
            weight=sc.nextDouble();

            persondata[i][0]=height;
            persondata[i][1]=weight;

            double BMI=(weight/(height*height));
            persondata[i][2]=BMI;

            if(BMI<=18.4)
            {
                weightStatus[i]="Underweight";
            }
            else if(BMI>=18.5 && BMI<=24.9)
            {
                weightStatus[i]="Normal";
            }
            else if(BMI>=25.0 && BMI<=39.9)
            {
                weightStatus[i]="Overweight";
            }
            else
            {
                weightStatus[i]="Obese";
            }

        }
        for(int i=0;i<p;i++)
        {
            System.out.println("for person " + (i + 1));
            System.out.println("Weight=" + persondata[i][1]);
            System.out.println("Height=" + persondata[i][0]);
            System.out.println("BMI=" + persondata[i][2]);
            System.out.println("Status="+weightStatus[i]);
        }
    }
}