class Solution {
    fun dailyTemperatures(temperatures: IntArray): IntArray {
        val n = temperatures.size
        val resultArr = IntArray(n)

        val stack = ArrayDeque<Int>()

        for(currentDay in 0..n-1){
            val currentTemp = temperatures[currentDay]
            
            while(!stack.isEmpty() && currentTemp > temperatures[stack.last()]){
                val previousDay = stack.removeLast()
                resultArr[previousDay] = currentDay - previousDay
            }
            stack.addLast(currentDay)
        }
        return resultArr
    }
}
