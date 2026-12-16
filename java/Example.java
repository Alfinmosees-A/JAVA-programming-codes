import java.util.*;
import java.util.ArrayList;
class Example
{
    public static void main(String[] args)
    {
        ArrayList<String> arr=new ArrayList();
        int i;
        Scanner in=new Scanner(System.in);
        //int n=in.nextInt();
        arr.add(in.next());
        arr.add(in.next());
        arr.add(in.next());

        System.out.println(arr.get(1));
    }
}