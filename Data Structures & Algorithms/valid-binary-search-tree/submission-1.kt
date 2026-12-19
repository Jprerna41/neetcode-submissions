/**
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */

class Solution {
    fun isValidBST(root: TreeNode?): Boolean {
        if(root == null){
            return false
        }
        val orderedList = mutableListOf<Int>()
        val list = isOrdered(root, orderedList)
        val check = list.zipWithNext().all { (a, b) -> a < b }
        println("Checking: ${list.toString()}")
        return check

    }

    fun isOrdered(root: TreeNode?, orderedList: MutableList<Int>): List<Int>{
        if(root == null){
            return emptyList()
        }
        if(root.left != null)
            isOrdered(root.left, orderedList)
        
        orderedList.add(root.`val`)

        if(root.right != null)
            isOrdered(root.right, orderedList)
        
        return orderedList
    }
}
