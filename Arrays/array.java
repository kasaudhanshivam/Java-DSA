package Arrays;

public class array {

    public static int getLargest(int num[]){
        int largest = Integer.MIN_VALUE;
        for(int i = 0; i< num.length; i++){
            if(largest<num[i]){
                largest = num[i];
            }
        }
        return largest;
    }


    public static int binarySearch(int arr[], int key){
        int start = 0;
        int end = arr.length - 1;
        while (start<=end) {
            int mid = (start+end)/2;
            if (arr[mid] == key) {
                return mid;
            }else if (arr[mid] > key) {
                end = mid - 1;
            }else{
                start = mid+1;
            }
        }
        return -1;
    }


    public static int[] reverseArray(int arr[]){
        int first = 0;
        int last = arr.length-1;
        while (first<last) {
            arr[first]=arr[first] + arr[last];
            arr[last] = arr[first] - arr[last];
            arr[first] = arr[first] - arr[last];
            first++;
            last--;
        }
        return arr;
    }


    public static void printPairs(int arr[]){
        int totalPairs = (arr.length*(arr.length-1))/2;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i+1; j < arr.length; j++) {
                System.out.print("(" + arr[i] + "," + arr[j] + "), ");
            }
            System.out.println();
        }
        System.out.println("Total pairs: "+totalPairs);
    }



    public static void printSubArrays(int arr[]){
        int totalSubArrays = (arr.length*(arr.length-1))/2;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j < arr.length; j++) {
                for (int k = i; k < j; k++) {
                    System.out.print(arr[k]);
                }
                System.out.println();
            }
            System.out.println();
        }
        System.out.println("Total SubArrays: "+totalSubArrays);
    }




    public static void main(String[] args) {
        int num[] = {1, 2, 3, 4, 5};
        // System.out.println(getLargest(num));
        // System.out.println(binarySearch(num, 5));
        // int arr[] = reverseArray(num);
        // for (int i = 0; i < arr.length; i++) {
        //     System.out.print(arr[i]+" ");
        // }


        // printPairs(num);
        printSubArrays(num);
    }
}
