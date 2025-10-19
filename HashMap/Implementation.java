import java.util.ArrayList;
import java.util.LinkedList;

public class Implementation {
    static class HashMap<K, V>{
        private class Node{
            K key;
            V value;

            public Node(K key, V value) {
                this.key=key;
                this.value=value;
            }
        }

        private LinkedList<Node> buckets[];
        int n=0;

        @SuppressWarnings("unchecked")
        public HashMap(){
            this.buckets = new LinkedList[4];
            for (int i = 0; i < buckets.length; i++) {
                this.buckets[i] = new LinkedList<>();
            }
        }

        private int hashFunction(K key){
            int hc = key.hashCode();
            // in range
            hc = Math.abs(hc);
            return hc%buckets.length;
        }

        private int searchInLL(int idx, K key){
            LinkedList<Node> ll = buckets[idx];
            for(int i = 0; i<ll.size();i++){
                Node node = ll.get(i);
                if(node.key==key){
                    return i;
                }
            }
            return -1;
        }

        @SuppressWarnings("unchecked")
        private void rehash(){
            LinkedList[] oldBucket = buckets;
            buckets = new LinkedList[buckets.length*2];
            for(int i = 0;i<buckets.length;i++){
                buckets[i] = new LinkedList<>();
            }

            for(int i = 0;i<oldBucket.length;i++){
                LinkedList<Node> ll = oldBucket[i];
                for(int j = 0; j<ll.size();j++){
                    Node n = ll.remove();
                    put(n.key, n.value);
                }
            }
        }

        public void put(K key, V value){  // O(lambda) -> O(1)
            int buckIdx = hashFunction(key);
            int dataIdx = searchInLL(buckIdx, key);

            if(dataIdx==-1){
                buckets[buckIdx].add(new Node(key, value));
                n++;
            }else{
                buckets[buckIdx].get(dataIdx).value = value;
            }

            // rehash
            double lambda = (double)n/buckets.length;
            if(lambda>2.0){
                rehash();
            }
        }

        public boolean containsKey(K key){  // O(1)
            int buckIdx = hashFunction(key);
            int dataIdx = searchInLL(buckIdx, key);

            return dataIdx!=-1;
        }

        public V get(K key){  // O(1)
            int buckIdx = hashFunction(key);
            int dataIdx = searchInLL(buckIdx, key);

            if(dataIdx==-1){
                return null;
            }else{
                return buckets[buckIdx].get(dataIdx).value;
            }
        }

        public V remove(K key){  // O(1)
            int buckIdx = hashFunction(key);
            int dataIdx = searchInLL(buckIdx, key);

            if(dataIdx==-1){
                return null;
            }else{
                return buckets[buckIdx].remove(dataIdx).value;
            }
        }

        public ArrayList<K> keySet(){
            ArrayList<K> keys = new ArrayList<>();
            for(int i = 0;i<buckets.length;i++){
                LinkedList<Node> ll = buckets[i];
                for (Node node : ll) {
                    keys.add(node.key);
                }
            }
            return keys;
        }

        public boolean isEmpty(){
            return n==0;
        }

    }
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("India", 1500);
        map.put("China", 2000);
        map.put("Russia", 4500);
        map.put("US", 500);
        map.put("Pakistan", 100);

        ArrayList<String> keys = map.keySet();

        for (String key : keys) {
            System.out.println(key+":" + map.get(key));
        }

        System.out.println(map.remove("Pakistan"));
        System.out.println(map.get("Pakistan"));
    }
}
