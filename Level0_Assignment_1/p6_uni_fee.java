public class p6_uni_fee {
    public static void main(String[] args) {
        int fee=125000;
        int discountPercent=10;

        double discout=fee*0.1;

        System.out.println("The discount amount is INR "+discout+" and final discounted fee is INR "+(fee-discout));
    }
}