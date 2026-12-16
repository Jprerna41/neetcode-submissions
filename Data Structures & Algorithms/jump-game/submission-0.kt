class Solution {
    fun canJump(nums: IntArray): Boolean {

        val n = nums.size
        var dest = n-1

        for(i in n-2 downTo 0){
            if(i + nums[i] >= dest){
                dest = i
            }
        }
        return dest == 0 

        

    }
}
