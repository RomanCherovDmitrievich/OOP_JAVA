import java.util.HashMap;
import java.util.Map;

public class Test {
    public static void main(String[] args) {
        Hashtable<String, String> table = new Hashtable<>();
        table.put("key1", "value1");
        table.put("key2", "value2");

        HashMap<String, String> map = new HashMap<>(table);
        map.put(null, "nullValue");

        Hashtable<String, String> newTable = new Hashtable<>();

        for (Map.Entry<String, String> entry : map.entrySet()) {
            newTable.put(entry.getKey(), entry.getValue());
        }
        for (Map.Entry<String, String> entry : newTable.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}
