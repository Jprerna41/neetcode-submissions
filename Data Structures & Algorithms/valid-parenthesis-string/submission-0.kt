class Solution {
    fun checkValidString(s: String): Boolean {

        var minOpen = 0
        var maxOpen = 0

        for (char in s) {
            when (char) {
                '(' -> {
                    minOpen++
                    maxOpen++
                }
                ')' -> {
                    minOpen--
                    maxOpen--
                }
                '*' -> {
                    minOpen-- 
                    maxOpen++
                }
            }

            if (maxOpen < 0) 
                return false
            if (minOpen < 0) 
                minOpen = 0
        }

        return minOpen == 0
    }
}
