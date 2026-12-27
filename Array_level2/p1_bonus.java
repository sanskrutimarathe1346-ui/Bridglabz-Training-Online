import java.util.Scanner;

public class p1_bonus {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        double[] exp=new double[10];
        double[] salary=new double[10];
        double[] new_salary=new double[10];
        double[] bonus=new double[10];

        int totalbonus=0;
        int totaloldsal=0;
        int totalnewsalary=0;

        for(int i=0; i<10; i++)
        {
            System.out.println("Enter emp experience=");
            exp[i]=sc.nextInt();
            System.out.println("Enter emp salary=");
            salary[i]=sc.nextInt();

        }
        for(int i=0; i<10; i++)
        {
            if(exp[i]>5)
            {
                bonus[i]=salary[i]*0.05;

            }
            else
            {
                bonus[i]=salary[i]*0.02;
            }
            new_salary[i]=salary[i]+bonus[i];

            totalbonus+=bonus[i];
            totalnewsalary+=new_salary[i];
            totaloldsal+=salary[i];

        }

        for(int i=0; i<10; i++)
        {
            System.out.println("Employee "+(i+1));
            System.out.println("Old salary= "+salary[i]);
            System.out.println("Bonus= "+bonus[i]);
            System.out.println("New salary= "+new_salary[i]);

        }
        System.out.println("Total bonus= "+totalbonus);
        System.out.println("Total old salary= "+totaloldsal);
        System.out.println("Total new salary= "+totalnewsalary);



    }
}