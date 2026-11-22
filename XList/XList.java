import java.util.*;

public class XList {
    String[] transform(ListNode list){
        ArrayList<String> xs = new ArrayList<>();
        while (list!=null) {
            String current = "x".repeat(list.info);
            xs.add(current);
            list = list.next;
        }
        String[] strarray = xs.toArray(String[]::new);
        return strarray;
    }
}