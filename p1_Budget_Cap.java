public class p1_Budget_Cap {
    public static void main(String[] args) {
        int[] parcle={400, 600, 350, 800, 200};

        int tot_load=0;

        for(int i=0; i<parcle.length; i++)
        {
           tot_load=tot_load+parcle[i];

           if(tot_load>1500)
           {
               tot_load=tot_load-parcle[i];
               System.out.print("| Skipped:"+parcle[i]);
           }
           else
           {
               System.out.print("| Loaded:"+parcle[i]);
           }
        }
        System.out.println();
        System.out.println("Total Loaded Value: Rs "+tot_load);
    }
}