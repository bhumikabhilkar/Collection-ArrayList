package collections.list;
import java.util.ArrayList;
import java.util.Collections;
public class ArrayList24 {
    public static void main(String[] args)
    {
        ArrayList<Swiggy> al= new ArrayList<Swiggy>();
        al.add(new Swiggy(202,"Pizza"));
        al.add(new Swiggy(102,"Burger"));
        al.add(new Swiggy(303,"cold coffee"));
        Collections.sort(al);
        for (Swiggy s: al)
        {
            System.out.println(s.OrderId+" - "+s.OrderName);
        }

    }
}
