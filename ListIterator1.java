package collections.list;
import java.util.ArrayList;
import java.util.ListIterator;
public class ListIterator1
{ public static void main(String[] args) {
    ArrayList al=new ArrayList();
    al.add("Lenovo"); al.add("Hp");
    al.add("Dell");
    ListIterator li= al.listIterator();
    while (li.hasNext())
    {
        String ss =(String)li.next();
        System.out.println(ss);
    }
}
}
