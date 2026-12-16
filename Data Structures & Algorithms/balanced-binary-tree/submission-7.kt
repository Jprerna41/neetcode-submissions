/**
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */

class Solution {
    var bal=true
    fun isBalanced(root: TreeNode?): Boolean {
        isBalancedUtil(root)
        return bal

    }
    fun isBalancedUtil(root: TreeNode?): Boolean {
        if(root == null) return true
        val l = height(root.left)
        val r = height(root.right)
        val balanced = abs(l - r) <= 1
        if(!balanced){
            bal=false
        }
        isBalanced(root.left)
        isBalanced(root.right)
        return balanced
    }

    fun height(root: TreeNode?): Int {
        if(root == null) return 0
        else return 1 + maxOf(height(root.left), height(root.right))
    }
}
