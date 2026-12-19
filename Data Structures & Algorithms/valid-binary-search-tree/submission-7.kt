/**
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */

class Solution {
    // fun isValidBST(root: TreeNode?): Boolean {
    //     if(root == null){
    //         return true
    //     }
    //     val list = mutableListOf<Int>()
    //     val isOrderedList = isOrdered(root, list)
    //     return isOrderedList.zipWithNext().all { (a, b) -> a < b }

    // }

    // fun isOrdered(root: TreeNode?, list: MutableList<Int>): List<Int>{
    //     if(root != null && root.left != null)
    //         isOrdered(root.left, list)
        
    //     list.add(root!!.`val`)

    //     if(root != null && root.right != null)
    //         isOrdered(root.right, list)
        
    //     return list
    // }


        fun isValidBST(root: TreeNode?): Boolean {
        val list = mutableListOf<Int>()
        inOrder(root, list)
        return list.zipWithNext().all { (a, b) -> a < b }
    }

    private fun inOrder(root: TreeNode?, list: MutableList<Int>) {
        if (root == null) return // Safe early return removes the need for `!!`
        
        inOrder(root.left, list)
        list.add(root.`val`)
        inOrder(root.right, list)
    }
}
