import java.util.ArrayList;

public class Implementation {
    static class Heap{
        ArrayList<Integer> heap;
        Heap() {
            heap = new ArrayList<>();
        }

        public void add(int data){
            heap.add(data);

            int childIdx = heap.size()-1;
            int parentIdx = (childIdx-1)/2;
            while(heap.get(childIdx)<heap.get(parentIdx)){
                // swap
                int temp = heap.get(childIdx);
                heap.set(childIdx, heap.get(parentIdx));
                heap.set(parentIdx, temp);

                childIdx = parentIdx;
                parentIdx = (childIdx-1)/2;
            }
        }

        public int peek(){
            return heap.get(0);
        }

        private void heapify(int idx){  // minHeap
            int leftIdx = 2*idx+1;
            int rightIdx = 2*idx+2;
            int minIdx = idx;

            if(leftIdx<heap.size() && heap.get(leftIdx)<heap.get(minIdx)){
                minIdx=leftIdx;
            }
            if(rightIdx<heap.size() && heap.get(rightIdx)<heap.get(minIdx)){
                minIdx=rightIdx;
            }
            
            if(minIdx!=idx){
                // swap
                int temp = heap.get(idx);
                heap.set(idx, heap.get(minIdx));
                heap.set(minIdx, temp);

                heapify(minIdx);  // ye recursive call if k bahar isliye nahi kiya qki Parent pehle hi dono children se chhota hoga To min-heap property already valid hai.
            }
        }

        public int remove(){
            int removed = heap.get(0);

            heap.set(0, heap.get(heap.size()-1));
            heap.set(heap.size()-1, removed);

            heap.remove(heap.size()-1);

            heapify(0);

            return removed;
        }

        public boolean isEmpty(){
            return heap.isEmpty();
        }
    }


    public static void main(String[] args) {
        Heap hp = new Heap();

        hp.add(3);
        hp.add(4);
        hp.add(8);
        hp.add(1);
        hp.add(9);

        while(!hp.isEmpty()){
            System.out.print(hp.remove() + " ");
        }

    }
}
