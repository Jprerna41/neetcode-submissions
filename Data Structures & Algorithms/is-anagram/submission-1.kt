class Solution {
    fun isAnagram(s: String, t: String): Boolean {
        if (s.length != t.length) {
            return false
        }
        val map = hashMapOf<Char, Int>()

        for (ch in s) {
            map[ch] = (map[ch] ?: 0) + 1
        }

        for (ch in t) {
            val count = map[ch] ?: 0
            if (count == 0) {
                return false
            }
            map[ch] = count - 1
        }
        return true
    }
}
