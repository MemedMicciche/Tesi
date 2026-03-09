import java.util.LinkedList;
import java.lang.reflect.Method;
public class Runner {
    public static void main(String[] args) {
        try {
            Class<?> c = Class.forName("problem1");
            Method m = c.getMethod("getPlans");
            LinkedList plans = (LinkedList) m.invoke(null);
            if (plans != null && !plans.isEmpty()) {
                System.out.println(plans.getFirst().toString());
            } else {
                System.out.println("Nessun piano trovato.");
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}