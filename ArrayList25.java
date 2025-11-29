package collections.list;
import java.util.ArrayList;
import java.util.Collections;
public class ArrayList25 {
    public static void main(String[] args) {
        ArrayList<Flipkart> fk= new ArrayList<Flipkart>();
        fk.add(new Flipkart(202,"Lenovo"));
        fk.add(new Flipkart(106,"HP"));
        fk.add(new Flipkart(303,"Dell"));
        Collections.sort(fk, new FlipkartProdId());
        for (Flipkart f : fk)
        {
            System.out.println(f.prodId+" - "+f.prodName);

        }
    }
}
