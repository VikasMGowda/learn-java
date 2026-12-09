
import java.util.ArrayList;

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

        System.out.println("Common Students: " + result);
    }
    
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
}
