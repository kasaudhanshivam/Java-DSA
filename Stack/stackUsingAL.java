import java.util.ArrayList;

public class stackUsingAL {
    static class Stack{
        static ArrayList<Integer> list = new ArrayList<>();
        // isEmpty
        public static boolean isEmpty(){
            return list.isEmpty();
        }
        
        // push
        public static void push(int data){
            list.add(data);
        }

        // pop
        public static int pop(){
            if(isEmpty()){
                return -1;
            }
            int popped = list.get(list.size()-1);
            list.remove(list.size()-1);
            return popped;
        }

        // peek
        public static int peek(){
            if(isEmpty()){
                return -1;
            }
            return list.get(list.size()-1);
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
