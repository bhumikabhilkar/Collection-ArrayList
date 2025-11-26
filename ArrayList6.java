package collections.list;
import java.util.ArrayList;

public class ArrayList6 {
    public static void main(String[] args)
    {
        ArrayList<Swiggy> al = new ArrayList <Swiggy>();
        al.add(new Swiggy(101, "poha"));
        al.add(new Swiggy(102, "upma"));
        al.add(new Swiggy(103, "Dosa"));
        for (Swiggy s : al)
        {
            System.out.println(s.OrderId+ "-" +s.OrderName);
        }

    }
}
