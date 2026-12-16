class Solution {
    fun largestRectangleArea(heights: IntArray): Int {
        val n = heights.size
        val stack = ArrayDeque<Int>()
        var maxArea = 0

        for(i in 0..n){

            val currHeight = if (i == n) 0 else heights[i]

            while(stack.isNotEmpty() && currHeight < heights[stack.last()]){
                val height = heights[stack.removeLast()]
                val width = if (stack.isEmpty()) i else i - stack.last() - 1
                maxArea = max(maxArea, height * width)     
            }
            stack.addLast(i)
        }
        return maxArea
    }
}
