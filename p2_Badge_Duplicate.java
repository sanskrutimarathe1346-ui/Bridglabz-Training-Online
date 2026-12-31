public class p2_Badge_Duplicate {
    public static void main(String[] args) {
      String[] name={"Aarav","Diya","Aarav","Kabir","Diya"};
      int[] badge={12,25,12,31,25};
      int count=0;

      for(int i=0; i<badge.length; i++)
      {
          boolean duplicate=false;
          for(int j=0; j<i; j++)
          {
              if(badge[i]==badge[j])
              {
                  duplicate=true;
                  break;

              }
          }
          if(duplicate)
          {
              System.out.println("[#"+badge[i]+"]"+name[i]+" -> DUPLICATE_BLOCKED ");

          }
          else
          {
              count++;
              System.out.println("[#"+badge[i]+"]"+name[i]+" -> ALLOWED");
          }
      }
        System.out.println("Unique Attendees Admitted: "+count);
    }
}