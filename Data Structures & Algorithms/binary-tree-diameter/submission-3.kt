/**
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */

class Solution {

    private var maxDiameter = 0
    fun diameterOfBinaryTree(root: TreeNode?): Int {
        if(root == null) return 0
        height(root)
        return maxDiameter
    }

    private fun height(root: TreeNode?): Int {
        if (root == null) return 0 
        val l = height(root!!.left)
        val r = height(root!!.right)
        maxDiameter = maxOf(maxDiameter, (l+r))
        return 1 + maxOf(height(root.left),height(root.right))
    }
}
