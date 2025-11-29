package collections.list;
import java.util.ArrayList;
import java.util.Collections;

public class ArrayList22 {
    public static void main(String[] args)
    {
        ArrayList<Integer> al=new ArrayList<Integer>();
        al.add(100); al.add(200); al.add(500); al.add(400); al.add(300);
        System.out.println(al);
        Collections.sort(al);
        System.out.println(al);
    }
}
