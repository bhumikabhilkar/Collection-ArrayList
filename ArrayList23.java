package collections.list;
import java.util.ArrayList;
import java.util.Collections;

public class ArrayList23 {
    public static void main(String[] args) {
        ArrayList<String> al = new ArrayList<String>();
        al.add("Success");
        al.add("Cyber");
        al.add("Training");
        al.add("Deccan");
        System.out.println(al);
        Collections.sort(al);
        System.out.println(al);
    }
}
