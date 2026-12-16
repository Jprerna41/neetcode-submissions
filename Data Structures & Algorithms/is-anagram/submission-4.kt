class Solution {
    fun isAnagram(s: String, t: String): Boolean {
        if(s.length != t.length)
            return false

        if(s.toList().sorted() == t.toList().sorted())
            return true

        return false
    }
}
