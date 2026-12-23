import java.util.ArrayList;
import java.util.List;

public class Problem3 {
    public static void main(String[] args)
    {

         int marks[][] = {
            {80,70,90},
            {60,80,70},
            {100,90,80}
        };
       List<Integer> list1 = find_avg_student(marks);
        for (int i = 0; i < list1.size(); i++) {
          System.out.println("Student "+i+" avg marks="+list1.get(i));
        }
       List<Integer> list2 = find_avg_subject(marks);
       for (int i = 0; i < list2.size(); i++) {
            System.out.println("Subject "+i+" avg marks="+list2.get(i));
        }
   
    }
    static List<Integer> find_avg_student(int marks[][])
   {
      List<Integer> lst=new ArrayList<>();
      for(int i=0;i<marks.length;i++)
         {
            int sum=0;
            for(int j=0;j<marks[0].length;j++)
               {
                  sum+=marks[i][j];
               }
            lst.add(sum/(marks[0].length));
            
         }
      return lst;
      
   }
    static List<Integer> find_avg_subject(int marks[][])
   {
       List<Integer> lst=new ArrayList<>();
      for(int i=0;i<marks[0].length;i++)
         {
            int sum=0;
            for(int j=0;j<marks.length;j++)
               {
                  sum+=marks[j][i];
               }
            lst.add(sum/(marks.length));
            
          }
          return lst;
            
    }
    
}
