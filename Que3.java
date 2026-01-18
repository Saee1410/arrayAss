public class Que3 {
    public static int maxProfit(int prices[]){
        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for(int i = 0; i< prices.length; i++){
            if(prices[i] < minPrice){
                minPrice = prices[i];
            }else {
                int profit = prices[i] - minPrice;
                maxProfit = Math.max(maxProfit, profit);
            }
        }
        return maxProfit;
    }
    public static void main(String[] args){
        int prices[] = {7, 1, 5, 3, 6, 4};
        int prices2[] = {7, 6, 4,  3, 1};
        System.out.println("Maximum profit is: " + maxProfit(prices));
        System.out.println("Maximum profit is: " + maxProfit(prices2));
    }
}
