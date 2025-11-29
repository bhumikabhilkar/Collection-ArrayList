package collections.list;
import java.util.Comparator;

public class FlipkartProdName implements Comparator<Flipkart> {
    int status;
    public int compare(Flipkart f1, Flipkart f2){
        status = f1.prodName.compareTo(f2.prodName);
        return status;
    }
}
