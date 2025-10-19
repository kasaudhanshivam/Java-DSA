public class practice {
    static String digits[]={"zero","one","two","three","four","five","six","seven","eight","nine"};

    public static void integerToWords(int n){
        if(n==0){
            return;
        }
        integerToWords(n/10);
        System.out.print(digits[n%10] + " ");
    }

    public static int length(String s, int n){
        if(s.equals("")){
            return n;
        }
        return length(s.substring(1), n+1);
    }

    public static void towerOfHanoi(int n, String src, String helper, String dest) {
        if (n == 1) {
            System.out.println("transfer disk " + n + " from " + src + " to " + dest);
            return;
        }

        // Step 1: Move top n-1 disks from src to helper, using dest as helper
        towerOfHanoi(n - 1, src, dest, helper);

        // Step 2: Move the nth disk from src to dest
        System.out.println("transfer disk " + n + " from " + src + " to " + dest);

        // Step 3: Move the n-1 disks from helper to dest, using src as helper
        towerOfHanoi(n - 1, helper, src, dest);
    }

    public static void main(String[] args) {
        // integerToWords(12345);
        String s = "Shivam";
        // System.out.println(length(s, 0));
        towerOfHanoi(3, "A", "B", "C");
    }
}
