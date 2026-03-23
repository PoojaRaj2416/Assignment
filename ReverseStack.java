public class ReverseStack {
    import java.util.Stack;


        static void insertAtBottom(Stack<Integer> stack, int x) {
            if (stack.isEmpty()) {
                stack.push(x);
                return;
            }
            int temp = stack.pop();
            insertAtBottom(stack, x);
            stack.push(temp);
        }

        static void reverse(Stack<Integer> stack) {
            if (!stack.isEmpty()) {
                int temp = stack.pop();
                reverse(stack);
                insertAtBottom(stack, temp);
            }
        }

        public static void main(String[] args) {
            Stack<Integer> stack = new Stack<>();
            stack.push(1);
            stack.push(2);
            stack.push(3);

            System.out.println("Original: " + stack);
            reverse(stack);
            System.out.println("Reversed: " + stack);
        }
    }
}
