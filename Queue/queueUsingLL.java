public class queueUsingLL {
    static class Node{
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }
    static class Queue{
        static Node front = null;
        static Node rear = null;

        public static boolean isEmpty(){
            return front == null && rear == null;
        }

        public static void add(int k){  // TC = O(1)
            Node newNode = new Node(k);
            if(front == null){
                front = rear = newNode;
            }
            rear.next = newNode;
            rear = rear.next;
        }

        public static int remove(){  // TC = O(1)
            if(isEmpty()){
                System.out.println("Queue is empty !");
                return -1;
            }
            int removed = front.data;
            if(front == rear){
                front = rear = null;
            }
            front = front.next;
            return removed;
        }

        public static int peek(){
            if(rear == front){
                System.out.println("Queue is empty !");
                return -1;
            }
            return front.data;
        }

        public static void print(){
            Node temp = front;
            while(temp != null){
                System.out.print(temp.data + " <- ");
                temp = temp.next;
            }
            System.out.println();
        }
        
    }
    public static void main(String[] args) {
        Queue q = new Queue();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        q.print();
        q.remove();
        q.remove();
        q.add(45);
        q.add(41);
        q.add(00);
        q.remove();
        q.remove();
        q.remove();
        q.print();
    }    
}