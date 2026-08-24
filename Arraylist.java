import java.util.ArrayList;
public class Arraylist{
    public static void main(String[]args){
        ArrayList<Integer> a1=new ArrayList<>();

        a1.add(10);
        a1.add(20);
        a1.add(30);
    
        System.out.println(a1);
        System.out.println(a1.get(1));
        a1.remove(2);
        System.out.println(a1);
    }
}