package collections.list;
import java.util.ArrayList;
import java.util.Iterator;
public class ArrayList17
{ public static void main(String[] args) {
    ArrayList<String> al = new ArrayList<String>();
    al.add("Hp"); al.add("Dell"); al.add("Acer");
    al.add("Lenovo");
    System.out.println(al);
    Iterator<String> i= al.iterator();
    while(i.hasNext())
    {
        String info=i.next();
        if(info.equals("Acer"))
        {i.remove();
        }
    }
    for (String ss: al)
        System.out.println(ss);
}
}
