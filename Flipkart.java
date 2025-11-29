package collections.list;
import java.util.Comparator;
public class Flipkart {
    int prodId;
    String prodName;
    int status;

    Flipkart(int prodId, String prodName) {
        this.prodId = prodId;
        this.prodName = prodName;
    }

    public int compareTo(Object o) {
        Flipkart s = (Flipkart) o;
        if (prodId == s.prodId) {
            status = 0;
        } else if (prodId > s.prodId) {
            status = 1;
        } else if (prodId < s.prodId) {
            status = -1;
        }
        return status;
    }
}
