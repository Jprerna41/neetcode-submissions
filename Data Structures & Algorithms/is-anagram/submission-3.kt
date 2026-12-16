class Solution {
    fun isAnagram(s: String, t: String): Boolean {
        val sList = s.toList()
        val tList = t.toList()

        if(sList.sorted() == tList.sorted())
            return true

        return false
    }
}
