class Solution {
    fun evalRPN(tokens: Array<String>): Int {

        val stack = ArrayDeque<Int>()

        for(i in 0 until tokens.size){
            if(tokens[i].last().isDigit()){
                stack.addLast(tokens[i].toInt())
            }else{
                val b = stack.removeLast()
                val a = stack.removeLast()
                when (tokens[i].last()) {
                    '+' -> stack.addLast(a + b)
                    '-' -> stack.addLast(a - b)
                    '*' -> stack.addLast(a * b)
                    '/' -> stack.addLast(a / b)
                }
            }
        }
        return stack.removeLast()
    }
}
