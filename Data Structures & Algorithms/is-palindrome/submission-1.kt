class Solution {
    fun isPalindrome(s: String): Boolean {
        val result = s.filter { it.isLetterOrDigit() }.lowercase()
        return result == result.reversed()
    }
}
