/**
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */

class Solution {
    var maxSum = Int.MIN_VALUE

    fun maxPathSum(root: TreeNode?): Int {
        postOrder(root)
        return maxSum
    }
    fun postOrder(root: TreeNode?): Int{
        if(root == null) return 0

        val left = maxOf(postOrder(root.left), 0)
        val right = maxOf(postOrder(root.right),0)
            
        maxSum = maxOf(maxSum, root.`val` + left + right)
        return root.`val` + maxOf(left, right)
    }
    
}
