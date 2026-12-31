public class p4_profit_loss {
    public static void main(String[] args) {
        int c_price=129;
        int s_price=191;
         int profit=s_price-c_price;
         double per=(double)profit/c_price;

        System.out.println("The Cost Price is INR "+c_price+"  and Selling Price is INR "
                +s_price+" The Profit is INR "+profit+" and the profit Percentage is "+(per*100));
    }
}