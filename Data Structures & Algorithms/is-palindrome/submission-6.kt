//optimized version
class Solution {
    fun isPalindrome(s: String): Boolean {
        val s = s.filterNot { it.isWhitespace() }.lowercase()
        
        val n = s.length
        var i = 0
        var j = n-1

        while(i < j){
            if(!s[i].isLetterOrDigit()) {
                i++
                continue
            }
            if(!s[j].isLetterOrDigit()) {
                j--
                continue
            }

            if(s[i] != s[j])
                return false
            i++
            j--
        }
        return true
    }
}