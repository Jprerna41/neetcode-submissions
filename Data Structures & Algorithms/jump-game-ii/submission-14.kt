class Solution {
    fun jump(nums: IntArray): Int {
        if (nums.size <= 1) return 0

        var jumpCount = 0
        var currEnd = 0
        var farthest = 0

        for(i in nums.indices){
            farthest = max(farthest, i + nums[i])

            if(i == currEnd){
                jumpCount++
                currEnd = farthest

                if(currEnd >= nums.size-1)
                  break
            } 
        }
        return jumpCount
    }
}
