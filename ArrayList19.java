package collections.list;
import java.util.ArrayList;
import java.util.ListIterator;

public class ArrayList19 {
    public static void main(String[] args)
    {
        ArrayList <Swiggy> al = new ArrayList<Swiggy>();
        al.add(new Swiggy(101,"Pizza"));
        al.add(new Swiggy(102,"Burger"));
        al.add(new Swiggy(101,"cold coffee"));

        ListIterator<Swiggy> li = al.listIterator();
        li.add(new Swiggy(404,"Misal"));
        while(li.hasNext())
        {
            Swiggy s=li.next();
            if(s.OrderName.equals("Burger")){
                li.remove();
            }
            if(s.OrderName.equals("Pizza")){
                li.set(new Swiggy(101,"Sandwich"));

            }
            for (Swiggy ss : al)
            {
                System.out.println(ss.OrderId+" - "+ss.OrderName);
            }

        }
    }
}
