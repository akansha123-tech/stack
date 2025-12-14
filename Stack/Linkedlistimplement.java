
public class Linkedlistimplement {
    public static class Node { // user-defined data type
        int val;
        Node next;

        Node(int x) {
            val = x;
        }
    }

    public static class Llstack { // user-defined data structure
        private Node head = null;
        private int size = 0;

        void push(int x) {
            Node temp = new Node(x);
            temp.next = head;
            head = temp;
            size++;
        }

        void display() {
            Node temp = head;
            while (temp != null) {
                System.out.print(temp.val + " ");
                temp = temp.next;
            }
            System.out.println();
        }

        int size() {
            return size;
        }

        boolean isEmpty() {
            return size == 0;
        }

        int pop() {
            if (head == null) {
                System.out.println("Stack is empty");
                return -1;
            }
            int x = head.val;
            head = head.next;
            size--;
            return x;
        }

        int peek() {
            if (head == null) {
                System.out.println("Stack is empty");
                return -1;
            }
            return head.val;
        }
    }

    public static void main(String[] args) {
        Llstack st = new Llstack();
        st.push(4);
        st.display();
        st.push(5);
        st.display();
        st.push(1);
        st.display();
        System.out.println("Size: " + st.size());
        st.pop();
        st.display();
        System.out.println("Size: " + st.size());
        st.push(7);
        st.push(8);
        st.display();
    }
}
