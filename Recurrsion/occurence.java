// package Recurrsion;

public class occurence {

    public static int lastOccurrence(int[] arr, int key, int i){
        if(i==-1){
            return -1;
        }
        if(arr[i]==key){
            return i;
        }
        return lastOccurrence(arr, key, i-1);
    }

    

    public static void main(String[] args) {
        int[] arr = {5, 5, 5, 5};
        System.out.println(lastOccurrence(arr, 5, arr.length-1));
    }
}