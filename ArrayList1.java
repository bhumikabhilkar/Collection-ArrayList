package collections.list;
import java.util.ArrayList;
public class ArrayList1 {
    public static void main(String[] args){
        ArrayList al = new ArrayList();
        al.add(100);
        al.add(200); al.add(300);
        System.out.println(al);

        al.add('a'); al.add(29.5f);
        System.out.println(al);

        al.add(null);
        System.out.println(al);

    }
}
