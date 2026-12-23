import java.util.Scanner;

public class P3_Overlap_Rectangle_Checker {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("enter zone 1 cordinates:(x1,y1),(x2,y2)=");
        int x1=sc.nextInt();
        int y1=sc.nextInt();
        int x2=sc.nextInt();
        int y2=sc.nextInt();

        System.out.println("enter zone 2 cordinates:(x3,y3),(x4,y4)=");
        int x3=sc.nextInt();
        int y3=sc.nextInt();
        int x4=sc.nextInt();
        int y4=sc.nextInt();

        int width=Math.min(x2,x4)-Math.max(x1,x3);
        int height=Math.min(y2, y4)-Math.max(y1,y3);

        if(width > 0 && height > 0)
        {
            System.out.println("Zones Overlap: Yes");
            System.out.println("Overlap Area: "+(width*height)+" sq.m");
        }
        else
        {
            System.out.println("No overlapping");
        }
        sc.close();
    }
}
