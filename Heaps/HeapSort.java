public class HeapSort {
    
    public static void heapify(int[] nums, int idx, int n){
        int leftIdx = 2*idx+1;
        int rightIdx = 2*idx+2;
        int maxIdx = idx;

        if(leftIdx < n && nums[leftIdx] > nums[maxIdx]){
            maxIdx=leftIdx;
        }
        if(rightIdx < n && nums[rightIdx] > nums[maxIdx]){
            maxIdx=rightIdx;
        }

        if(maxIdx!=idx){
            // swap
            int temp = nums[maxIdx];
            nums[maxIdx] = nums[idx];
            nums[idx] = temp;

            heapify(nums, maxIdx, n);
        }
    }

    public static void heapSort(int[] nums){
        int n = nums.length;
        // build maxHeap
        for(int i = n/2;i>=0;i--){
            heapify(nums, i, n);
        }

        // push largest at end and call heapify
        for(int i = n-1;i>=0;i--){
            // swap
            int temp = nums[0];
            nums[0] = nums[i];
            nums[i] = temp;

            heapify(nums, 0, i);
        }
    }
    
    public static int[] sortArray(int[] nums) {
        // this problem belongs to heap sort
        heapSort(nums);
        return nums;
    }

    public static void main(String[] args) {
        int[] nums = {4, 3, 2, 5 ,6, 7, 8};
        nums = sortArray(nums);
        for (int i = 0; i < nums.length; i++) {
            System.out.print(nums[i] + " ");
        }
    }
}
