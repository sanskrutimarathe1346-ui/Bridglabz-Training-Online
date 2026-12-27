import java.util.Scanner;

public class p6_height_mean {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] heights=new int[11];
        double total=0.0;

        for(int i=0; i<heights.length; i++)
        {
            System.out.println("Enter Height=");
            heights[i]=sc.nextInt();
            total+=heights[i];
        }
        System.out.println("Mean height of football team ="+(total/11));
    }
}