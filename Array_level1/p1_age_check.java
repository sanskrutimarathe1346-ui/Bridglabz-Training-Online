import java.util.Scanner;

public class p1_age_check {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] ages=new int[10];

        for(int i=0; i<ages.length; i++)
        {
            System.out.println("Enter Age=");
            ages[i]=sc.nextInt();
        }
        for(int i=0; i<ages.length; i++)
        {

            if(ages[i]>=18)
            {
                System.out.println("Student with age "+ages[i]+" can vote");
            }
            else if(ages[i]<0)
            {
                System.out.println("Invalid age");
            }
            else
            {
                System.out.println("Student with age "+ages[i]+" cannot vote");
            }
        }
    }
}