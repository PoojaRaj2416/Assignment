
    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public class SinglyLinkedList {
        Node head;

        // 1. Display all elements
        public void display() {
            Node temp = head;
            if (temp == null) {
                System.out.println("List is empty");
                return;
            }
            while (temp != null) {
                System.out.print(temp.data + " -> ");
                temp = temp.next;
            }
            System.out.println("null");
        }

        // 2. Insert at beginning
        public void insertAtBeginning(int data) {
            Node newNode = new Node(data);
            newNode.next = head;
            head = newNode;
        }

        // 3. Insert at end
        public void insertAtEnd(int data) {
            Node newNode = new Node(data);

            if (head == null) {
                head = newNode;
                return;
            }

            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }

        // 4. Delete node with given value
        public void delete(int key) {
            if (head == null) return;

            // If head needs to be deleted
            if (head.data == key) {
                head = head.next;
                return;
            }

            Node temp = head;
            Node prev = null;

            while (temp != null && temp.data != key) {
                prev = temp;
                temp = temp.next;
            }

            if (temp == null) {
                System.out.println("Value not found");
                return;
            }

            prev.next = temp.next;
        }

        // 5. Count nodes
        public int countNodes() {
            int count = 0;
            Node temp = head;

            while (temp != null) {
                count++;
                temp = temp.next;
            }

            return count;
        }

        public static void main(String[] args) {
            SinglyLinkedList list = new SinglyLinkedList();

            // Insert elements
            list.insertAtBeginning(10);
            list.insertAtBeginning(5);
            list.insertAtEnd(20);
            list.insertAtEnd(30);

            // Display list
            System.out.println("Linked List:");
            list.display();

            // Count nodes
            System.out.println("Total nodes: " + list.countNodes());

            // Delete a node
            list.delete(20);
            System.out.println("After deleting 20:");
            list.display();
        }
    }
}
