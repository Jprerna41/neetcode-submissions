class Solution {
    fun maxProfit(prices: IntArray): Int {
        var maxProfit = 0
        var minBuyPrice = prices[0]

        for(i in 1 until prices.size){
            if (minBuyPrice > prices[i]) {
                minBuyPrice = prices[i]
            }

            if (minBuyPrice < prices[i]) {
                maxProfit = maxOf(maxProfit, prices[i] - minBuyPrice)
            }
        }
        return maxProfit
    }
}
