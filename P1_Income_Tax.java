import java.util.*;
public class P1_Income_Tax
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Salary=");
        double salary=sc.nextDouble();
        double tax=0;

        if(salary<=300000)
        {
            tax=0;
        }
        else if(salary<=700000)
        {
            tax=(salary-300000)*0.05;
        }
        else if(salary<=1200000)
        {
            tax=20000+(salary-700000)*0.10;
        }
        else 
        {
            tax=70000+(salary-1200000)*0.15;
        }
        double cess=tax*0.4;
        double totaltax=tax+cess;
        double netincome=salary-totaltax;

        System.out.println("Base Tax= "+tax);
        System.out.println("Cess (4%)= "+cess);
        System.out.println("Total Tax= "+totaltax);
        System.out.println("Net Take-Home= "+netincome);

        sc.close();
        

    }

}