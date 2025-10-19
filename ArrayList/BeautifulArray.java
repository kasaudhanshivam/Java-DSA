import java.util.ArrayList;

public class BeautifulArray {
    public static ArrayList<Integer> beautiful(int n) {
        ArrayList<Integer> ans = new ArrayList<>();
        ans.add(1);
        for (int i = 2; i <= n; i++) {
            ArrayList<Integer> temp = new ArrayList<>();
            // First add all odd numbers
            for (int j = 0; j < ans.size(); j++) {
                int e = ans.get(j);
                if (2 * e - 1 <= n)
                    temp.add(2 * e - 1);
            }
            // Then add all even numbers
            for (int j = 0; j < ans.size(); j++) {
                int e = ans.get(j);
                if (2 * e <= n)
                    temp.add(2 * e);
            }
            ans = temp;
        }
        return ans;
    }

    public static void main(String[] args) {
        // Not solved !! (Shraddha se nhi smjh aya ab striver se krunga aage)
        System.out.println(beautiful(5));
    }
}
