class Solution {
    fun isAnagram(s: String, t: String): Boolean {
        if(s.length != t.length)
            return false

        val map1 = hashMapOf<Char, Int>()
        val map2 = hashMapOf<Char, Int>()

        for(ch in s){
            map1[ch] = (map1[ch] ?: 0) + 1
        }

        for(ch in t){
            map2[ch] = (map2[ch] ?: 0) + 1
        }
        if(map1 == map2)
            return true
        return false
    }
}
