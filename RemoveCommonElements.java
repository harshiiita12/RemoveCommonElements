import java.util.ArrayList;
import java.util.LinkedList;

public class RemoveCommonElements {
    public static void main(String[] args) {
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("A");
        arrayList.add("B");
        arrayList.add("C");
        arrayList.add("D");
        arrayList.add("E");

        LinkedList<String> linkedList = new LinkedList<>();
        linkedList.add("C");
        linkedList.add("E");

        arrayList.removeAll(linkedList);

        System.out.println(arrayList);
    }
}

