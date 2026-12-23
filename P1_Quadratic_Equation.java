import java.util.Scanner;

public class P1_Quadratic_Equation {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter values=");
        double a=sc.nextDouble();
        double b=sc.nextDouble();
        double c=sc.nextDouble();

        if(a==0)
        {
            System.out.println("Invalid Quadratic Equation");

        }
        else
        {
            double D=((b*b) - (4*a*c));

            System.out.println("Discriminant: "+D);

            if(D>0)
            {
                double root1= (-b+Math.sqrt(D))/(2*a);
                double root2= (-b-Math.sqrt(D))/(2*a);
                System.out.println(" Nature: Two Real Roots ");
                System.out.println("Root1 : "+root1+"| Root2 :"+root2);

            }
            else if(D==0)
            {
                double root=(-b)/(2*a);
                System.out.println("Repeated root  : "+root);

            }
            else
            {
                System.out.println("Complex (No Real Roots)");
            }

        }
        sc.close();

        
        
    }
}
