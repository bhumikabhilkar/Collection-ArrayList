package collections.list;
import java.util.ArrayList;
import java.util.Iterator;

public class ArrayList15 {
    public static void main(String[] args)
    {
        //normal collection
        ArrayList al1 = new ArrayList();
        al1.add("A"); al1.add("B"); al1.add("C");
        Iterator i=al1.iterator();

        while(i.hasNext())
        {
            String s=(String)i.next();
            System.out.println(s);
        }
        ArrayList al2 = new ArrayList();
        al2.add("X"); al2.add("Y"); al2.add("Z");
        Iterator ii=al2.iterator();

        while(ii.hasNext())
        {
            String ss=(String)ii.next();
            System.out.println(ss);
        }
        //Generic Collection



    }
}
