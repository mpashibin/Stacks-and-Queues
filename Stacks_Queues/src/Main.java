public class Main {

    public static void main(String[] args) {
        Stack testStack = new Stack();

        for(int i = 1; i < 11; i++) {
            testStack.push(i);
        }

        System.out.println("Top of the stack: " + testStack.peek());
        System.out.println(testStack.toString());

        System.out.println("The top of the stack was popped: " + testStack.pop());
        System.out.println(testStack.toString());


        Queue queue = new Queue();

        for(int i = 1; i < 11; i++) {
            queue.enqueue(i);
        }

        System.out.println("Front of the Queue: " + queue.peek());
        System.out.println(queue.toString());

        System.out.println("The front of the queue was dequeued: " + queue.dequeue());
        System.out.println(queue.toString());

        String notValidBrackets = "{()}[})";
        String validBrackets = "{()}[]()";

        System.out.println("This string of brackets is valid: " + checkBrackets(notValidBrackets));
        System.out.println("This string of brackets is valid: " + checkBrackets(validBrackets));
    }

    public static boolean checkBrackets(String bracketString) {

        StackDA<Character> stack = new StackDA<>();

        for (int i = 0; i < bracketString.length(); i++) {
            char ch = bracketString.charAt(i);

            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            }
            else if (ch == ')' || ch == '}' || ch == ']') {
                if (stack.isEmpty()) {
                    return false;
                }
                char top = stack.pop();
                if ((ch == ')' && top != '(') ||
                        (ch == '}' && top != '{') ||
                        (ch == ']' && top != '[')) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }
}
