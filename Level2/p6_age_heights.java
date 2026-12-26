import java.util.Scanner;
public class p6_age_heights {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter ages=");
        int age1=sc.nextInt();
        int age2=sc.nextInt();
        int age3=sc.nextInt();
        System.out.println("Enter heights=");
        int h1=sc.nextInt();
        int h2=sc.nextInt();
        int h3=sc.nextInt();

        if(age1<age2 && age1<age3)
        {
            System.out.println("Smallest is "+age1);
        }
        else if (age2<age1 && age2<age3)
        {
            System.out.println("Smallest is "+age2);
        }
        else
        {
            System.out.println("Smallest is "+age3);
        }

        if(h1>h2 && h1>h3)
        {
            System.out.println("Tallest is "+h1);
        }
        else if (h2>h1 && h2>h3)
        {
            System.out.println("Tallest is "+h2);
        }
        else
        {
            System.out.println("Tallest is "+h3);
        }




    }
}