package collections.list;
import java.util.ArrayList;
import java.sql.SQLOutput;
public class ArrayList10 {
    public static void main(String[] args)
    {
        ArrayList al1 = new ArrayList();
        al1.add(100); al1.add('x'); al1.add(true);
        System.out.println(al1);
        ArrayList al2 = new ArrayList();
        al2.addAll(al1);
        al2.add(100); al2.add('x'); al2.add(true);
        System.out.println(al2);

    }

}

//public boolean addAll(Collections)