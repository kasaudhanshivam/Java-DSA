import java.util.ArrayList;

public class PairSum1 {

    public static ArrayList findPair(ArrayList<Integer> list, int target){
        ArrayList<Integer> ans = new ArrayList<>();
        // Brute Force
        // int n = list.indexOf(target);
        // for(int i = 0; i< n;i++){
        //     for (int j = i+1; j < n; j++) {
        //         if(list.get(i)+list.get(j) == target){
        //             ans.add(list.get(i));
        //             ans.add(list.get(j));
        //             return ans;
        //         }
        //     }
        // }
        // return ans;

        // Optimal - 2 Pointers Approach
        int i = 0;
        int j = list.size()-1;
        while(i<j){
            if(list.get(i)+list.get(j) == target){
                ans.add(list.get(i));
                ans.add(list.get(j));
                return ans;
            }else if(list.get(i)+list.get(j) < target){
                i++;
            }else{
                j--;
            }
        }
        return ans;

    }
    
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        System.out.println(list);
        System.out.println(findPair(list, 5));
    }
}
