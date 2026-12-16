/**
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */

class Solution {
    fun isBalanced(root: TreeNode?): Boolean {

        fun check(node: TreeNode?): Int {
            if (node == null) return 0
            val l = check(node.left)
            if (l == -1) return -1
            val r = check(node.right)
            if (r == -1) return -1
            if (abs(l - r) > 1) return -1
            return 1 + maxOf(l, r)
        }
        return check(root) != -1
    }
}
