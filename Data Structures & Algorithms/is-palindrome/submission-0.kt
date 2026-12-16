class Solution {
    fun isPalindrome(s: String): Boolean {
        val result = s.filterNot { it.isWhitespace() }.lowercase()
        
        val n = result.length
        var i = 0
        var j = n-1

        while(i < j){
            if(!result[i].isLetterOrDigit()) {
                i++
                continue
            }
            if(!result[j].isLetterOrDigit()) {
                j--
                continue
            }

            if(result[i] != result[j])
                return false
            i++
            j--
        }
        return true
    }
}
