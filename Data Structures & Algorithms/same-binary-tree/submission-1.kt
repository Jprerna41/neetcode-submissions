/**
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */

class Solution {
    // fun isSameTree(p: TreeNode?, q: TreeNode?): Boolean {
    //     if(p == null && q == null) return true
    //     if (p == null || q == null) return false
    //     if(p.`val` != q.`val`) return false
        
    //     return isSameTree(p.left, q.left) && isSameTree(p.right, q.right)
    // }
    
    fun isSameTree(p: TreeNode?, q: TreeNode?): Boolean {
        val queue = ArrayDeque<Pair<TreeNode?, TreeNode?>>()
        queue.addLast(p to q)

        while (queue.isNotEmpty()) {
            val (node1, node2) = queue.removeFirst()

            // Both null: this branch matches, continue checking the rest of the queue
            if (node1 == null && node2 == null) continue
            
            // One is null or values differ: trees are not identical
            if (node1 == null || node2 == null || node1.`val` != node2.`val`) {
                return false
            }

            // Enqueue left children pair and right children pair
            queue.addLast(node1.left to node2.left)
            queue.addLast(node1.right to node2.right)
        }

        return true
    }
        

}
