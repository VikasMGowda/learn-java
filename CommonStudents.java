import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class CommonStudents {

    public static void main(String[] args) {

        ArrayList<String> batch1 = new ArrayList<>();

        batch1.add("amar");
        batch1.add("shivu");
        batch1.add("atharv");
        batch1.add("raju");

        ArrayList<String> batch2 = new ArrayList<>();

        batch2.add("vikas");
        batch2.add("manoj");
        batch2.add("amar");
        batch2.add("raju");

        ArrayList<String> result =
                getCommonStudents(batch1, batch2);

        ArrayList<String> result1 =
                getCommonStudentsFast(batch1, batch2);

        ArrayList<String> result2 =
                getCommonStudentsFaster(batch1, batch2);

        System.out.println("Common Students: " + result);
        System.out.println("Common Students Fast: " + result1);
        System.out.println("Common Students Faster: " + result2);
    }

    // Approach 1: ArrayList contains()
    public static ArrayList<String> getCommonStudents(
            ArrayList<String> list1,
            ArrayList<String> list2) {

        ArrayList<String> commonStudents = new ArrayList<>();

        for (int i = 0; i < list1.size(); i++) {

            if (list2.contains(list1.get(i))) {
                commonStudents.add(list1.get(i));
            }
        }

        return commonStudents;
    }

    // Approach 2: HashSet
    public static ArrayList<String> getCommonStudentsFast(
            ArrayList<String> list1,
            ArrayList<String> list2) {

        ArrayList<String> commonStudents = new ArrayList<>();

        HashSet<String> list1NamesSet = new HashSet<>();

        for (String name : list1) {
            list1NamesSet.add(name.toLowerCase());
        }

        for (String name : list2) {

            if (list1NamesSet.contains(name.toLowerCase())) {
                commonStudents.add(name);
            }
        }

        return commonStudents;
    }

    // Approach 3: HashMap
    public static ArrayList<String> getCommonStudentsFaster(
            ArrayList<String> list1,
            ArrayList<String> list2) {

        ArrayList<String> commonStudents = new ArrayList<>();

        HashMap<String, Boolean> list1NamesHashMap = new HashMap<>();

        for (String name : list1) {
            list1NamesHashMap.put(name.toLowerCase(), true);
        }

        for (String name : list2) {

            if (list1NamesHashMap.containsKey(name.toLowerCase())) {
                commonStudents.add(name);
            }
        }

        return commonStudents;
    }
}
