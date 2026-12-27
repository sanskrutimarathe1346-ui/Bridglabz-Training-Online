public class p2_Bank_Deposit_Rule {
    public static void main(String[] args) {

        int[] deposit={0, 99999, 1200, 5, 300};


        int total_audit=0;

        for(int d:deposit)
        {
            if(d==0)
            {
                System.out.println("Skipped canceled slip");

            }
            else if(d==99999)
            {
                System.out.println("Emergency freeze triggered!");
                break;
            }
            else
                total_audit+=d;
        }
        System.out.println("Audited Valid Total: Rs "+total_audit);
    }
}