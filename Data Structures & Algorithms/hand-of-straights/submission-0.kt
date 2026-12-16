class Solution {
    fun isNStraightHand(hand: IntArray, groupSize: Int): Boolean {
        if (hand.size % groupSize != 0) return false

        var treeMap = TreeMap<Int, Int>()
        for(i in hand.indices){
            treeMap[hand[i]] = treeMap.getOrDefault(hand[i], 0) + 1
        }

        while (treeMap.isNotEmpty()) {
            val firstCard = treeMap.firstKey()
            
            for (i in 0 until groupSize) {
                val currentCard = firstCard + i
                val count = treeMap[currentCard] ?: 0
                
                if (count == 0) return false
                
                if (count == 1) {
                    treeMap.remove(currentCard)
                } else {
                    treeMap[currentCard] = count - 1
                }
            }
        }
        
        return true

    }
}
