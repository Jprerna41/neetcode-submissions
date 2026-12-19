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
        if(preorder.size != inorder.size)
            return null
        
        inorderMap = inorder.indices.associateBy { inorder[it] }
        val root = build(preorder, 0, inorder.lastIndex)
        return root
    }

    fun build(preorder: IntArray, startIndex: Int, endIndex: Int): TreeNode?{
        if(startIndex > endIndex) return null

        val rootValue = preorder[preIndex++]
        val node = TreeNode(rootValue)
        node.left = build(preorder, startIndex, inorderMap.getValue(rootValue) - 1 )
        node.right = build(preorder, inorderMap.getValue(rootValue) + 1, endIndex)

        return node
    }
}
