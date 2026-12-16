class Solution {
    fun carFleet(target: Int, position: IntArray, speed: IntArray): Int {

        val stack = ArrayDeque<Double>()
        val map = HashMap<Int, Int>()        
        for(pos in 0..position.size-1){
            map[position[pos]] = speed[pos] ?: 0
        }

       val sortedMap = map.toSortedMap(compareByDescending { it })
       for((key, value) in sortedMap){
            val time = ((target - key).toDouble() / value)
            if(stack.isEmpty() || time > stack.peekFirst())
                stack.addFirst(time)
       }

       println("$stack")
       return stack.size
    }
}
