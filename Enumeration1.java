package collections.list;
import java.util.Enumeration;
import java.util.Vector;

public class Enumeration1 {
    public static void main(String[] args){
        Vector a=new Vector();
        a.add(100); a.add(200); a.add(300);
        Enumeration e= a.elements();
        while (e.hasMoreElements())
        {
            Integer i=(Integer)e.nextElement();
            System.out.println(i);
        }
    }

}
