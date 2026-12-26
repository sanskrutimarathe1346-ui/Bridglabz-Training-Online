import java.util.Scanner;

public class p3_remarks {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter marks out of 100=");
        int m1=sc.nextInt();
        int m2=sc.nextInt();
        int m3=sc.nextInt();
        int total=m1+m2+m3;
        double percentage = (total / 300.0) * 100;


        if(percentage>=80)
        {
            System.out.println("Average marks="+(total/3));
            System.out.println("Grade:A");
            System.out.println("Remark:Level4,above agency normalised standards");
        }
        else if(percentage>=70 && percentage<=79)
        {
            System.out.println("Average marks="+(total/3));
            System.out.println("Grade:B");
            System.out.println("Remark:Level3,agency normalised standards");
        }
        else if(percentage>=60 && percentage<=69)
        {
            System.out.println("Average marks="+(total/3));
            System.out.println("Grade:C");
            System.out.println("Remark:Level2,below but approaching agency normalised standards");
        }
        else if(percentage>=50 && percentage<=59)
        {
            System.out.println("Average marks="+(total/3));
            System.out.println("Grade:D");
            System.out.println("Remark:Level1,well below agency normalised standards");
        }
        else if(percentage>=40 && percentage<=49)
        {
            System.out.println("Average marks="+(total/3));
            System.out.println("Grade:E");
            System.out.println("Remark:Level1,too below agency normalised standards");
        }
        else
        {
            System.out.println("Average marks="+(total/3));
            System.out.println("Grade:R");
            System.out.println("Remark:Remedial standards");
        }


    }
}