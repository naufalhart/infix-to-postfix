import java.util.*;

class Node {
    char value;
    Node prev;

    Node(char value) {
        this.value = value;
    }
}

class Stack {
    Node top;
    int length = 0;

    Stack() {};

    public boolean isEmpty() {
        if (this.length == 0) {
            return true;
        }
        return false;
    }

    public void push(char value) {
        Node new_node = new Node(value);

        if (this.isEmpty()) {
            this.top = new_node;
            this.length++;
        }
        else {
            new_node.prev = this.top;
            this.top = new_node;
            this.length++;
        }
    }

    public Node pop() {
        if (this.isEmpty()) {
            return null;
        }
        else {
            Node current = this.top;
            this.top = this.top.prev;
            current.prev = null;
            this.length--;
            return current;
        }
    }

    public Node peek() {
        if (this.isEmpty()) {
            return null;
        }
        return this.top;
    }
}

public class Nov06_2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Input expression: ");
        String expression = scan.nextLine();

        Stack stack = new Stack();
        ArrayList<Character> output = new ArrayList<>();
        for (int i = 0; i < expression.length(); i++) {
            char token = expression.charAt(i);

            if (Character.isDigit(token) || Character.isLetter(token)) {
                output.add(token);
            }
            else if (Nov06_2.isOperator(token)) {
                if (!stack.isEmpty() && Nov06_2.precedence(token) <= Nov06_2.precedence(stack.peek().value)) {
                    output.add(stack.pop().value);
                }
                stack.push(token);
            }
            else if (token == '(') {
                stack.push(token);
            }
            else if (token == ')') {
                while (!stack.isEmpty() && stack.peek().value != '(') {
                    output.add(stack.pop().value);
                }
                stack.pop();
            }
        }

        while (!stack.isEmpty()) {
            output.add(stack.pop().value);
        }

        System.out.println(output);

        scan.close();
    }

    public static boolean isOperator(char token) {
        if (token == '+' ||
                token == '-' ||
                token == '*' ||
                token == '/') {
            
            return true;
        }
        return false;
    }

    public static int precedence(char token) {
        if (token == '+' || token == '-') {
            return 1;
        }
        else if (token == '*' || token == '/') {
            return 2;
        }
        else {
            return -1;
        }
    }
}