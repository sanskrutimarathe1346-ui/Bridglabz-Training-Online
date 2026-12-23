import java.util.Scanner;

public class P6_University_Score {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        System.out.println("Enter marks out of 100=");
        int m1=sc.nextInt();
        int m2=sc.nextInt();
        int m3=sc.nextInt();
        double percentage=0;
        double score=0;

        if(m1<40 || m2<40 || m3<40)
        {
            System.out.println("Result=Fail");
        }
        else
        {
            percentage=(m1+m2+m3)/3.0;
            score=percentage/10;

            System.out.println("Percentage : "+percentage);
            System.out.println(" Score:  : "+score+"/10");

            if(score>=8.5 && m1>=50 && m2>=50 && m3>=50)
            {
                System.out.println("Standing :First Division with Distinction");
            }
            else if(score>=6.0)
            {
                System.out.println("Standing :First Division");
            }
            else if(score >= 4.0)
            {
                System.out.println("Standing :Pass");
            }
            else
            {
                System.out.println("Fail");
            }

        }
        sc.close();
        

        

    }
}
