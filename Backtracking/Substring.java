import java.util.*;

public class Substring {
    public static ArrayList<String> possibleStrings(String s, int i, String ans) {
        ArrayList<String> list = new ArrayList<>();
        if (i == s.length()) {
            list.add(ans);
            return list;
        }

        ArrayList<String> include = possibleStrings(s, i + 1, ans + s.charAt(i));
        ArrayList<String> exclude = possibleStrings(s, i + 1, ans);

        list.addAll(include);
        list.addAll(exclude);

        return list;
    }

    public static ArrayList<String> findPermutation(String s) {
        return possibleStrings(s, 0, "");
    }

    public static void main(String[] args) {
        String s = "abc";
        ArrayList<String> l = findPermutation(s);
        System.out.println(l);
    }
}