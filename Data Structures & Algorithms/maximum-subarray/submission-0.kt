class Solution {
    fun maxSubArray(nums: IntArray): Int {

        if(nums.size == 0)
            return 0
        var maxSum = nums[0]
        var currSum = nums[0]
        for(i in 1 until nums.size){
            currSum = max(nums[i], currSum + nums[i])

            if(currSum >= maxSum){
                maxSum = max(currSum, maxSum)
            }
        }
        return maxSum

    }
}
