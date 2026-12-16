class Solution {
    fun mergeTriplets(triplets: Array<IntArray>, target: IntArray): Boolean {

        if(triplets.size == 0)
            return false
        var resultTriplet = intArrayOf(0, 0, 0)

        for(triplet in triplets)
        {
            if (triplet[0] > target[0] || triplet[1] > target[1] || triplet[2] > target[2]) {
                continue
            }

            resultTriplet[0] = max(triplet[0], resultTriplet[0])
            resultTriplet[1] = max(triplet[1], resultTriplet[1])
            resultTriplet[2] = max(triplet[2], resultTriplet[2])
            if (resultTriplet.contentEquals(target)) {
                return true
            }

        }
        return resultTriplet.contentEquals(target)
    }
}
