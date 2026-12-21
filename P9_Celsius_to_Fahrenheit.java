import java.util.Scanner;

public class P9_Celsius_to_Fahrenheit {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
        System.out.println("Measured Temperature:");
        int cel=sc.nextInt();

        System.out.println("Celsius : "+cel+" C");

        System.out.println("Fahrenheit: "+(((cel*0.9)/0.5)+32)+" F");

        if(cel>37.5)
        {
            System.out.println("Status : Fever Alert");
        }
        else
        {
            System.out.println("Normal Reading");
        }
        sc.close();
    }
}
