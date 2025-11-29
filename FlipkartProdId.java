package collections.list;
import java.util.Comparator;
public class FlipkartProdId implements Comparator<Flipkart> {
    int status;



    @Override
    public int compare(Flipkart fk1, Flipkart fk2) {

        if(fk1.prodId==fk2.prodId)
        {
            status=0;
        }else if (fk1.prodId==fk2.prodId){
            status=1;

        }else if (fk1.prodId==fk2.prodId){
            status=-1;

        }
        return status;
    }
}