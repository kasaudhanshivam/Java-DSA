import java.util.HashSet;
import java.util.Iterator;
class HashSetUsingJCF{
    public static void main(String[] args) {
        HashSet<String> cities = new HashSet<>();

        cities.add("Noida");
        cities.add("Banglore");
        cities.add("Delhi");
        cities.add("Utraula");

        System.out.println(cities);

        // Iteration on HashSet
        Iterator<String> itr = cities.iterator();
        while(itr.hasNext()){
            System.out.println(itr.next());
        }
    }
}