package collections.list;
import java.util.ArrayList;
public class ArrayList14 {
    public static void main(String[] args)
    {
        ArrayList<Integer> al= new ArrayList<Integer>();
        al.add(100);
        for (Integer i : al)
        {
            System.out.println(i);
        }
        Integer i=al.get(0);
        System.out.println(i);
    }
}
