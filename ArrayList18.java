package collections.list;
import java.util.ArrayList;
import java.util.ListIterator;
public class ArrayList18 {
    public static void main(String[] args)
    {
        System.out.println("start");
        ArrayList<Integer> al = new ArrayList<Integer>();
        al.add(100); al.add(200); al.add(300);


        ListIterator<Integer> li = al.listIterator();
        while (li.hasNext())
        {
            System.out.println(li.next());
        }
        System.out.println("--------------------");
        while(li.hasPrevious())
        {
            System.out.println(li.previous());
        }
        System.out.println("stop");
    }
}
