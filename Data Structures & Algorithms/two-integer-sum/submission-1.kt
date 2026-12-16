class Solution {
    fun twoSum(nums: IntArray, target: Int): IntArray {
        val resultArr = mutableListOf<Int>()

        if(nums.size <= 0)
            return intArrayOf()

        val map = hashMapOf<Int, Int>()
        for(index in nums.indices){
            map[nums[index]] = index
        }


        for(index in nums.indices)
        {
            val num = nums[index]
            val complement = target - num
            if (map.containsKey(complement) && map[complement] != index) {
                resultArr.add(index)
                resultArr.add(map[complement]!!)
                break
            }     
        }
        resultArr.sort()
        return resultArr.toIntArray()

    }
}
