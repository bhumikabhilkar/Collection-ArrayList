package collections.list;
import java.util.ArrayList;
public class ArrayList8 {
    public static void main(String[] args)
    {
        ArrayList al = new ArrayList();
        al.add(100); al.add(200); al.add('x'); al.add(true);
        System.out.println(al);
        al.add(1,200.5f);
        System.out.println(al);
        System.out.println(al.size()); //4
        al.remove(2);
        System.out.println(al);
        Integer i=100;
        al.remove(i);
        System.out.println(al);
    }

}
