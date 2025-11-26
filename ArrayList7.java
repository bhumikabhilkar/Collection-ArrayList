package collections.list;
import java.util.ArrayList;

class Sample
{
    public String toString()
    {
        return "Cyber Success";
    }
}
public class ArrayList7 {
    public static void main(String[] args) {
        ArrayList al = new ArrayList();
        System.out.println(al);
        al.add(100); //int -> Integer -> toString()
        al.add(200.5f); //float -> Float -> toString()
        al.add('x'); //char -> Character -> toString()
        al.add(true); //boolean-> Boolean -> toString()
        al.add(new Sample()); //Sample -> toString()
        System.out.println(al);
    }

}
