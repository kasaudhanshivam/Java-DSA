public class practice {
    public static void main(String[] args) {
        String path = "/home/user//Documents/../Pictures";
        String[] dir = path.split("/");
        for (Object elem : dir) {
            System.out.print(elem+"   ");
        }
    }
}