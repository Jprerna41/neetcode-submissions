/**
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */

class Solution {
    val list = mutableListOf<Int>()

    fun kthSmallest(root: TreeNode?, k: Int): Int {
        kthSmallestNode(root, k )
        return list[k - 1]
    }

    fun kthSmallestNode(root: TreeNode?, k: Int) {
        if(root == null) return 

        kthSmallestNode(root.left, k)
        list.add(root.`val`)
        kthSmallestNode(root.right, k)
    }
}
