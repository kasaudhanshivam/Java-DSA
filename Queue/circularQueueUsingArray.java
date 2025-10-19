public class circularQueueUsingArray {
    static class Queue {
        static int[] arr;
        static int size;
        static int rear;
        static int front;

        public Queue(int n) {
            arr = new int[n];
            size = n;
            rear = -1;
            front = -1;
        }

        public static boolean isEmpty() {
            return rear == -1 && front == -1;
        }

        public static void add(int k) { // TC = O(1)
            if (front == (rear + 1) % size) {
                System.out.println("Queue is full !");
                return;
            }
            if (front == -1)
                front = 0; // adding first time
            rear = (rear + 1) % size;
            arr[rear] = k;
        }

        public static int remove() { // TC = O(n)
            if (isEmpty()) {
                System.out.println("Queue is empty !");
                return -1;
            }
            int removed = arr[front];
            if (front == rear) {
                front = rear = -1;
            } else {
                front = (front + 1) % size;
            }
            return removed;
        }

        public static int peek() {
            if (isEmpty()) {
                System.out.println("Queue is empty !");
                return -1;
            }
            return arr[front];
        }

        public static void print() {
            if (isEmpty()) {
                System.out.println("Queue is empty");
                return;
            }
            int i = front;
            while (true) {
                System.out.print(arr[i] + " <- ");
                if (i == rear)
                    break;
                i = (i + 1) % size;
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Queue q = new Queue(5);
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        q.print();
        q.remove();
        q.remove();
        q.print();
        q.add(1);
        q.add(2);
        q.add(2);
        q.add(2);
        q.add(2);
        q.print();
        System.out.println(q.peek());
    }
}