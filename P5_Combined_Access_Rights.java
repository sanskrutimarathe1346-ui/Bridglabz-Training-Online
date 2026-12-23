import java.util.Scanner;

public class P5_Combined_Access_Rights {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the permission code=");
        int code=sc.nextInt();


        if((code & 1)!=0)
        {
            System.out.println("View:yes");
        }
        else
        {
            System.out.println("View:No");
        }

        if((code & 2)!=0)
        {
            System.out.println("Edit:yes");
        }
        else
        {
            System.out.println("Edit:No");
        }

        if((code & 4)!=0)
        {
            System.out.println("Delete:yes");
        }
        else
        {
            System.out.println("Delete:No");
        }
        sc.close();

    }
}
