class Solution {
    fun hasDuplicate(nums: IntArray): Boolean {
        val hashset = hashSetOf<Int>()

        for(num in nums){
            if(hashset.contains(num)){
                return true
            }
            hashset.add(num)
        }
        return false
    }
}
