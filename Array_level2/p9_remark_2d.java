import java.util.Scanner;

public class p9_remark_2d {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no. of Students=");
        int std=sc.nextInt();

        double[][] studentdata=new double[std][5];
        String[] grades = new String[std];

        for(int i=0; i<std; i++) {
            double m1, m2, m3;

            System.out.println("Enter marks1=");
            m1 = sc.nextInt();
            System.out.println("Enter marks2=");
            m2 = sc.nextInt();
            System.out.println("Enter marks3=");
            m3 = sc.nextInt();

            studentdata[i][0] = m1;
            studentdata[i][1] = m2;
            studentdata[i][2] = m3;
            studentdata[i][3] = m1 + m2 + m3;


            double per = ((m1 + m2 + m3) / 300.0) * 100;
            studentdata[i][4] = per;
        }

        for(int i=0; i<std; i++)
        {

            if(studentdata[i][4]>=80)
            {
                System.out.println("Percentage="+studentdata[i][4]);
                System.out.println("Average marks="+(studentdata[i][3]/3));
                System.out.println("Grade:A");
                System.out.println("Remark:Level4,above agency normalised standards");
            }
            else if(studentdata[i][4]>=70 && studentdata[i][4]<=79)
            {
                System.out.println("Percentage="+studentdata[i][4]);
                System.out.println("Average marks="+(studentdata[i][3]/3));
                System.out.println("Grade:B");
                System.out.println("Remark:Level3,agency normalised standards");
            }
            else if(studentdata[i][4]>=60 && studentdata[i][4]<=69)
            {
                System.out.println("Percentage="+studentdata[i][4]);
                System.out.println("Average marks="+(studentdata[i][3]/3));
                System.out.println("Grade:C");
                System.out.println("Remark:Level2,below but approaching agency normalised standards");
            }
            else if(studentdata[i][4]>=50 && studentdata[i][4]<=59)
            {
                System.out.println("Percentage="+studentdata[i][4]);
                System.out.println("Average marks="+(studentdata[i][3]/3));
                System.out.println("Grade:D");
                System.out.println("Remark:Level1,well below agency normalised standards");
            }
            else if(studentdata[i][4]>=40 && studentdata[i][4]<=49)
            {
                System.out.println("Percentage="+studentdata[i][4]);
                System.out.println("Average marks="+(studentdata[i][3]/3));
                System.out.println("Grade:E");
                System.out.println("Remark:Level1,too below agency normalised standards");
            }
            else
            {
                System.out.println("Percentage="+studentdata[i][4]);
                System.out.println("Average marks="+(studentdata[i][3]/3));
                System.out.println("Grade:R");
                System.out.println("Remark:Remedial standards");
            }


        }
    }
}