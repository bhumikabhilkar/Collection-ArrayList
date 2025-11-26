package collections.list;
import java.util.ArrayList;
public class ArrayList20 {
    public static void main(String[] args)
    {
        ArrayList <String> al = new ArrayList<String>();
        al.add("Cyber"); al.add("Success"); al.add("Training");
        System.out.println(al);
        String[] s = al.toArray(new String[al.size()]);
        for ( int i=0; i<s.length; i++)
            System.out.println(s[i]);
    }
}
