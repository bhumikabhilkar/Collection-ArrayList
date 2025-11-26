package collections.list;
import java.util.ArrayList;
public class ArrayList12 {
    public static void main(String[] args)
    {
        ArrayList al1 = new ArrayList();
        al1.add(100); al1.add('x'); al1.add(true);
        ArrayList al2 = new ArrayList();
        al2.addAll(al1);
        al2.add(100); al2.add('x'); al2.add(true);
        System.out.println(al2);
        al2.removeAll(al1);
        System.out.println(al2);
        al2.retainAll(al1);
        System.out.println(al2);

    }
}
