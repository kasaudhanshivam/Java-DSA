package Arrays;

public class array2 {


    //prefix array
    public static int maxSubArray(int arr[]) {
        int totalSubArrays = (arr.length * (arr.length + 1)) / 2;
        int maxSubArray = Integer.MIN_VALUE;
        int currMax;

        int prefix[] = new int[arr.length];
        prefix[0] = arr[0];
        for (int i = 1; i < arr.length; i++) {
            prefix[i] = prefix[i-1] + arr[i];
        }
        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j < arr.length; j++) {
                currMax = i==0 ? prefix[j] : prefix[j] - prefix[i-1];
                // System.out.println(currMax);
                if (currMax > maxSubArray) {
                    maxSubArray = currMax;
                }
            }
        }
        System.out.println("Total SubArrays: " + totalSubArrays);
        return maxSubArray;
    }



    public static void kadane(int arr[]){
        int maxSum = Integer.MIN_VALUE;
        int currSum = 0;
        for (int i = 0; i < arr.length; i++) {
            currSum += arr[i];
            if (currSum > maxSum) {
                maxSum = currSum;
            }
            if (currSum < 0) {
                currSum = 0;
            }
        }
        System.out.println(maxSum);
    }



    public static void main(String[] args) {
        int arr[] = {1, -2, 6, -1, 3};
        // System.out.println(maxSubArray(arr));
        kadane(arr);


        
        
    }
}
