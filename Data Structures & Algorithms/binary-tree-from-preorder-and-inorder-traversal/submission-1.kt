/**
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */

class Solution {
    var preIndex = 0
    var inorderMap = mapOf<Int,Int>()
    fun buildTree(preorder: IntArray, inorder: IntArray): TreeNode? {

        inorderMap = inorder.indices.associateBy { inorder[it] }
        val root = build(preorder, 0, inorder.lastIndex)
        return root

    }

    fun build(preorder: IntArray, startIndex: Int, endIndex: Int): TreeNode?{
        if(startIndex > endIndex) return null
        
        val rootValue = preorder[preIndex++]
        val mid = inorderMap.getValue(rootValue)

        val node = TreeNode(rootValue)
        node.left = build(preorder, startIndex, mid - 1 )
        node.right = build(preorder, mid + 1, endIndex)

        return node
    }
}
