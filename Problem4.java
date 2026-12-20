import java.util.HashMap;

public class Problem4 {
    public static void main(String[] args) {
        int arr[]={3, 1, 3, 2, 1, 3, 4};
      HashMap<Integer,Integer> freq=new HashMap();
      for(int num:arr)
      {
          freq.put(num,freq.getOrDefault(num,0)+1);
      }
     for(int key:freq.keySet())
         {
             System.out.println(key+"->"+freq.get(key)+" players");
         }
        
    }
    
}
