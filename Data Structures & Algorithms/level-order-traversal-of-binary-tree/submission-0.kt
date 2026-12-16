/**
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */

class Solution {
    fun levelOrder(root: TreeNode?): List<List<Int>> {
        if(root == null) return emptyList()

        val queue = ArrayDeque<TreeNode?>()
        val resultList = mutableListOf<List<Int>>()

        queue.add(root)

        while(queue.isNotEmpty()){
            val levelList = mutableListOf<Int>()
            var size = queue.size
            while (size!=0){
                val node = queue.removeFirst()
                if(node != null)
                levelList.add(node.`val`)
                if(node != null && node.left != null)
                queue.add(node.left )
                if(node != null && node.right != null)
                queue.add(node.right)
                size--
                
            }
            resultList.add(levelList)
        }
        return resultList
    }
}
