public class Problem5 {
    public static void main(String[] args) {
        int arr[]={1, 2, 4, 5, 6};
        int N=arr.length+1;
        int sum=0;
        int expected_Sum=(N*(N+1)/2);
        for(int i:arr)
            {
                sum+=i;
                
            }
     System.out.println("Missing Seal Number: "+(expected_Sum-sum));
    }
}
