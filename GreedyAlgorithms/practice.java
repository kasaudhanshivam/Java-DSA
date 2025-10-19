public class practice {

    public static int kthOdd(int L, int R, int k){
        if(R%2==0){
            R--;
        }
        return R-(k*2)+2;
    }
// Input: L = -10, R = 10, K = 8
// Output: -5
// Explanation:  The odd Numbers in the range are -9, -7, -5, -3, -1, 1, 3, 5, 7, 9 and the 8th Largest odd number is -5

// Input: L = -3, R = 3, K = 1
// Output: 3

   public static void main(String[] args) {
       System.out.println(kthOdd(-10, 10, 8));
       System.out.println(kthOdd(-3, 3, 1));
   }
}
