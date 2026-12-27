public class p4_Equilibrium_Balance_Point {
    public static void main(String[] args) {

        int[] arr={1, 7, 3, 6, 5, 6};
        int n=arr.length;
        int leftsum[]=new int[n];
        int rightsum[]=new int[n];
        int slot=0;
        int weight=0;

        leftsum[0]=arr[0];
        rightsum[n-1]=arr[n-1];

        for(int i=1; i<n; i++)
        {
            leftsum[i]=leftsum[i-1]+arr[i];
        }
        for(int i=n-2; i>=0; i--)
        {
            rightsum[i]=rightsum[i+1]+arr[i];
        }

        for(int i=0; i<n; i++)
        {
            if(leftsum[i]==rightsum[i])
            {
                slot=i;
                weight=arr[i];
            }
        }
        if(slot==0)
        {
            System.out.println("No such slot");
        }
        else
        {
            System.out.println("Balance Point: Slot " + (slot + 1) + "(Weight: " + weight + ")");
        }

    }
}