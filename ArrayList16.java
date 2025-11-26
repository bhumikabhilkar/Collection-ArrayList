package collections.list;
import java.util.ArrayList;
import java.util.Iterator;
public class ArrayList16
{ public static void main(String[] args) {
//Generic Collections
    ArrayList<String> al2=new ArrayList<String>();
    al2.add("X"); al2.add("Y"); al2.add("Z");
//Normal Cursors
    Iterator ii=al2.iterator();
    while (ii.hasNext())
    {
        String ss=(String)ii.next();
        System.out.println(ss);
    }
//Generic Cursors
    Iterator<String> iii=al2.iterator();
    while (iii.hasNext())
        System.out.println(iii.next());
}
}