package collections.list;
import java.util.ArrayList;
public class ArrayList13
{ public static void main(String[] args) {
//Normal collection
    ArrayList al=new ArrayList();
    al.add(100);
//1 Approach
    for (Object o: al)
    {
        Integer i=(Integer)o;
        System.out.println(i);
    }
//2 Approach
    Object oo = al.get(0);
    Integer ii=(Integer)oo;
    System.out.println(ii);
}
}