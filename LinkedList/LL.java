
class LinkedList {
    public static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node head;
    public static Node tail;
    public static int size;

    public static void addFirst(int data) {
        // Step-1
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            tail = newNode;
            size++;
            return;
        }
        // Step-2
        newNode.next = head;
        // Step-3
        head = newNode;
        size++;
    }

    public static void addLast(int data) {
        // Step-1
        Node newNode = new Node(data);
        if (tail == null) {
            head = newNode;
            tail = newNode;
            size++;
            return;
        }
        // Step-2
        tail.next = newNode;
        // Step-3
        tail = newNode;
        size++;
    }

    public static void printLL() { // TC - O(n)
        if (head == null) {
            System.out.println("Empty LinkedList !");
            return;
        }
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("Null");
    }

    public static void add(int index, int data) {
        if (index == 0) {
            addFirst(data);
            return;
        }
        Node temp = head;
        for (int i = 1; i < index; i++) {
            temp = temp.next;
        }
        Node newNode = new Node(data);
        newNode.next = temp.next;
        temp.next = newNode;
        size++;
    }

    public static int removeFirst() {
        if (head == null) {
            System.out.println("LinkedList empty !");
            return Integer.MIN_VALUE;
        } else if (size == 1) {
            int removed = head.data;
            head = tail = null;
            size--;
            return removed;
        }
        int removed = head.data;
        head = head.next;
        size--;
        return removed;
    }

    public static int removeLast() {
        if (head == null) {
            System.out.println("LinkedList empty !");
            return Integer.MIN_VALUE;
        } else if (size == 1) {
            int removed = head.data;
            head = tail = null;
            size--;
            return removed;
        }
        Node temp = head;
        while (temp.next.next != null) {
            temp = temp.next;
        }
        int removed = temp.next.data;
        temp.next = null;
        tail = temp;
        size--;
        return removed;
    }

    public static int itrSearch(int key) { // O(n)
        Node temp = head;
        int idx = 0;
        while (temp != null) {
            if (temp.data == key) {
                return idx;
            }
            temp = temp.next;
            idx++;
        }
        return -1;
    }

    public static int recursiveSearch(Node head, int key) { // O(n)
        if (head.data == key) { // base case
            return 0;
        }
        if (head == null) {
            return -1;
        }
        int idx = recursiveSearch(head.next, key);
        if (idx == -1) {
            return -1;
        }
        return idx + 1;
    }

    // public static void reverse(){
    // Node prev = null;
    // Node curr = tail = head;
    // Node nxt;

    // while(curr != null){
    // nxt = curr.next;
    // curr.next = prev;
    // prev = curr;
    // curr = nxt;
    // }
    // head = prev;
    // }
    public static void reverse() {
        Node prev = null;
        Node curr = tail = head;
        Node nxt = curr.next;

        while (curr != null) {
            curr.next = prev;
            prev = curr;
            curr = nxt;
            if (curr != null) {
                nxt = curr.next;
            }
        }
        head = prev;
    }

    public static int deleteNthNodeFromEnd(int k) {
        if (k == size) {
            removeFirst();
        }
        int idxFromStart = size - k + 1;
        Node temp = head;
        for (int i = 1; i < idxFromStart - 1; i++) {
            temp = temp.next;
        }
        int removed = temp.next.data;
        temp.next = temp.next.next;
        return removed;
    }

    public static Node findMid(Node head) {
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    public static boolean isPalindrome() {
        if (head.next == null || head == null) {
            return true;
        }

        Node mid = findMid(head);

        Node prev = null;
        Node curr = mid;
        Node nxt;
        while (curr != null) {
            nxt = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nxt;
        }

        Node left = head;
        Node right = prev;
        while (right != null) {
            if (left.data != right.data) {
                return false;
            }
            left = left.next;
            right = right.next;
        }
        return true;
    }

    public static boolean detectCycle() { // Floyd's Cycle Algorithm
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                return true;
            }
        }
        return false;
    }

    public static void removeCycle() {
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                slow = head;

                if (slow == fast) {
                    while (fast.next != slow) {
                        fast = fast.next;
                    }
                } else {
                    while (slow.next != fast.next) {
                        slow = slow.next;
                        fast = fast.next;
                    }
                }

                fast.next = null;
                break;
            }
        }
    }

    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        ll.addFirst(3);
        ll.addFirst(2);
        ll.addFirst(1);
        ll.addLast(3);
        ll.addLast(2);
        ll.addLast(1);
        ll.addLast(4);
        // ll.tail.next = head;

        // System.out.println(ll.head.data);
        // System.out.println(ll.tail.data);

        // ll.add(5, 23);
        // printLL(ll.head);
        // System.out.println(ll.removeFirst());
        // System.out.println(ll.removeFirst());
        // System.out.println(removeLast());
        // ll.printLL();
        // System.out.println(ll.size);
        // System.out.println(ll.itrSearch(4));
        // System.out.println(ll.recursiveSearch(head, 4));
        // ll.reverse();
        // ll.printLL();
        // System.out.println(ll.deleteNthNodeFromEnd(7));
        // ll.printLL();
        // System.out.println(ll.isPalindrome());
        // System.out.println(ll.detectCycle());
        // ll.printLL();
        // ll.removeCycle();
        // System.out.println(ll.detectCycle());
        // ll.printLL();
    }
}