public class p5_First_Repeating_Element {
    public static void main(String[] args)
    {

        int[] arr={4, 7, 2, 7, 9, 2, 5};
        int n=arr.length;
        boolean found=false;

        for(int i=0; i<n-1; i++)
        {
            for(int j=i+1;j<n;j++)
            {
                if(arr[i]==arr[j])
                {
                    System.out.println("First Repeat Found: "+arr[i]+" (at Position: "+(j+1)+")");
                    found=true;
                }

            }
            if(found)
            {
                break;
            }
        }
        if(!found)
        {
            System.out.println("No repeated element found");
        }
    }
}