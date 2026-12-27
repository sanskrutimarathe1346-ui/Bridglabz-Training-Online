import java.util.Scanner;

public class p3_multiplication_table {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        int[] table=new int[10];
        System.out.println("Enter No=");
        int no= sc.nextInt();

        for(int i=0; i<table.length; i++)
        {
            table[i]=no*(i+1);
        }
        for(int i=0; i<table.length; i++)
        {
            System.out.println(no+" * "+(i+1)+" = "+ table[i]);
        }

    }
}