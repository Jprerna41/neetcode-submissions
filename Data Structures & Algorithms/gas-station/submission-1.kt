class Solution {
    fun canCompleteCircuit(gas: IntArray, cost: IntArray): Int {
        var totalGas = 0
        var totalCost = 0
        var startIndex = 0
        
        for(i in gas.indices){
            totalGas += gas[i]
            totalCost += cost[i]
        }

        if(totalGas < totalCost)
            return -1
        var currentGas = 0
        for(i in 0 until gas.size){
            currentGas += gas[i] - cost[i]
            if(currentGas < 0){
                startIndex = i+1
                currentGas = 0
            }
        }
        return startIndex
    }
}
