class Solution {
    fun partitionLabels(s: String): List<Int> {
        if (s.isEmpty())
            return listOf(0)

        val resultList = mutableListOf<Int>()
        var i = 0
    
        while (i < s.length) {
            val ch = s[i]
            val startIndex = i
            var endIndex = s.lastIndexOf(ch)

            var j = startIndex + 1
            while (j < endIndex) {
                val lastIndexOfNextChar = s.lastIndexOf(s[j])
                if (lastIndexOfNextChar > endIndex) {
                    endIndex = lastIndexOfNextChar
                }
                j++
            }

            resultList.add(endIndex - startIndex + 1)
            i = endIndex + 1
        }
        return resultList
    }
}
