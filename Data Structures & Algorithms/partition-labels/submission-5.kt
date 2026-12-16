class Solution {
    fun partitionLabels(s: String): List<Int> {
        if (s.isEmpty())
            return listOf(0)

        val resultList = mutableListOf<Int>()

        var nextValidStart = 0
        for(i in s.indices){
            if (i < nextValidStart) continue 

            val ch = s[i]
            val startIndex = i
            var endIndex = s.lastIndexOf(ch)
            val substr = s.substring(startIndex, endIndex+1)

            for(j in (startIndex+1)..s.lastIndex)
            {
                if (j >= endIndex) break 
                val char = s[j]
                val lastIndexOfNextChar = s.lastIndexOf(char)
                
                if (lastIndexOfNextChar > endIndex) {
                    endIndex = lastIndexOfNextChar
                }
            }

            resultList.add(endIndex - startIndex + 1)
            nextValidStart = endIndex + 1
        }
    
        // var i = 0
        // while (i < s.length) {
        //     val ch = s[i]
        //     val startIndex = i
        //     var endIndex = s.lastIndexOf(ch)

        //     var j = startIndex + 1
        //     while (j < endIndex) {
        //         val lastIndexOfNextChar = s.lastIndexOf(s[j])
        //         if (lastIndexOfNextChar > endIndex) {
        //             endIndex = lastIndexOfNextChar
        //         }
        //         j++
        //     }

        //     resultList.add(endIndex - startIndex + 1)
        //     i = endIndex + 1
        // }
        return resultList
    }
}
