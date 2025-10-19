import java.util.LinkedList;

public class stackUsingLL {
    static class Stack{
        static LinkedList<Integer> list = new LinkedList<>();
        // isEmpty
        public static boolean isEmpty(){
            return list.isEmpty();
        }
        
        // push
        public static void push(int data){
            list.addFirst(data);
        }

        // pop
        public static int pop(){
            if(isEmpty()){
                return -1;
            }
            int popped = list.getFirst();
            list.removeFirst();
            return popped;
        }

        // peek
        public static int peek(){
            if(isEmpty()){
                return -1;
            }
            return list.getFirst();
        }
    } 
    public static void main(String[] args) {
        Stack st = new Stack();
        st.push(4);
        st.push(3);
        st.push(2);
        st.push(1);
        System.out.println(st.pop());
        System.out.println(st.peek());
        while(!st.isEmpty()){
            System.out.println(st.pop());
        }
        System.out.println(st.peek());
    }
}
