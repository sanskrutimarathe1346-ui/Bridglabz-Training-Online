public class Problem2 {
    public static void main(String[] args) {
         int arr[]={4, -15, 6, 9, 7, 11};
        
        for(int i=0;i<arr.length;i++)
            {
                if(arr[i]<(-10))
                {
                    System.out.println("Skipped Glitch:"+arr[i]);
                }
                if(arr[i]>8)
                {
                    System.out.println("Danger Spike Halted at Reading: #"+(i+1)+" "+arr[i]+"C");
                    break;
            }
    }
}
    
}
