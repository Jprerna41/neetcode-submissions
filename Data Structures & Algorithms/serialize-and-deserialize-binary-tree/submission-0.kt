/**
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */

class Codec {
    private val NULL_MARKER = "N"
    private val DELIMITER = ","
    private var sb = StringBuilder("")


    // Encodes a tree to a single string.
    fun serialize(root: TreeNode?): String {

         val sb = StringBuilder()
        serializeHelper(root, sb)
        return sb.toString()
    }

    private fun serializeHelper(node: TreeNode?, sb: StringBuilder) {
        if (node == null) {
            sb.append(NULL_MARKER).append(DELIMITER)
            return
        }
        sb.append(node.`val`).append(DELIMITER)
        serializeHelper(node.left, sb)
        serializeHelper(node.right, sb)
    }


    //Decodes your encoded data to tree.
    fun deserialize(data: String): TreeNode? {
         if (data.isEmpty()) return null
        
        val nodes = ArrayDeque(data.split(DELIMITER))
        return deserializeHelper(nodes)
    }

    private fun deserializeHelper(nodes: ArrayDeque<String>): TreeNode? {
        if (nodes.isEmpty()) return null
        
        val nodeValue = nodes.removeFirst()
        if (nodeValue == NULL_MARKER || nodeValue.isEmpty()) {
            return null
        }

        val node = TreeNode(nodeValue.toInt())
        node.left = deserializeHelper(nodes)
        node.right = deserializeHelper(nodes)
        return node
    }
}
