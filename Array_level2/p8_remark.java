import java.util.Scanner;

public class p8_remark {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no. of Students=");
        int std=sc.nextInt();
        int[] m1=new int[std];
        int[] m2=new int[std];
        int[] m3=new int[std];
        int[] total=new int[std];
        double[] percentage = new double[std];

        for(int i=0;i<std;i++)
        {
            System.out.println("Enter marks1=");
            m1[i]=sc.nextInt();
            System.out.println("Enter marks2=");
            m2[i]=sc.nextInt();
            System.out.println("Enter marks3=");
            m3[i]=sc.nextInt();

            total[i]=m1[i]+m2[i]+m3[i];
            percentage[i]=(total[i]/300.0)*100;

        }
        for(int i=0; i<std; i++)
        {
            if(percentage[i]>=80)
            {
                System.out.println("Percentage="+percentage[i]);
                System.out.println("Average marks="+(total[i]/3));
                System.out.println("Grade:A");
                System.out.println("Remark:Level4,above agency normalised standards");
            }
            else if(percentage[i]>=70 && percentage[i]<=79)
            {
                System.out.println("Percentage="+percentage[i]);
                System.out.println("Average marks="+(total[i]/3));
                System.out.println("Grade:B");
                System.out.println("Remark:Level3,agency normalised standards");
            }
            else if(percentage[i]>=60 && percentage[i]<=69)
            {
                System.out.println("Percentage="+percentage[i]);
                System.out.println("Average marks="+(total[i]/3));
                System.out.println("Grade:C");
                System.out.println("Remark:Level2,below but approaching agency normalised standards");
            }
            else if(percentage[i]>=50 && percentage[i]<=59)
            {
                System.out.println("Percentage="+percentage[i]);
                System.out.println("Average marks="+(total[i]/3));
                System.out.println("Grade:D");
                System.out.println("Remark:Level1,well below agency normalised standards");
            }
            else if(percentage[i]>=40 && percentage[i]<=49)
            {
                System.out.println("Percentage="+percentage[i]);
                System.out.println("Average marks="+(total[i]/3));
                System.out.println("Grade:E");
                System.out.println("Remark:Level1,too below agency normalised standards");
            }
            else
            {
                System.out.println("Percentage="+percentage[i]);
                System.out.println("Average marks="+(total[i]/3));
                System.out.println("Grade:R");
                System.out.println("Remark:Remedial standards");
            }


        }

    }
}