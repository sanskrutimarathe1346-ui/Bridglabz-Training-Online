
public class Problem1 {
    public static void main(String[] args)
    {

        int arr[]={180, 220, 195, 310, 275, 200};
        double sum=0;
        int index=0;
        int max=arr[0];
        for(int i:arr)
            {
                 sum=sum+i;

            }
        System.out.println("6-Month Average:="+(sum/arr.length));

        for(int i=0;i<arr.length;i++)
        {

        if(arr[i]>max)
                {
                    max=arr[i];
                     index=i;
                }
        }
         System.out.println("Peak Month :Month "+(index+1)+" ("+max+")units");

        double avg=(sum/arr.length);
        int count=0;
        for(int i:arr)
            {
                 if(i>avg)
                 {
                     count++;
                 }

            }

        System.out.println("Above-Average Mos :"+count);

    }
    
}
