import JSHOP2.*;
public class Math_Distance implements Calculate {
    public Term call(List args) {
        try {
            String s = args.toString();
            s = s.replace("(", "").replace(")", "").replace(",", "").trim();
            String[] parts = s.split("\\s+");
            double x1 = Double.parseDouble(parts[0]);
            double y1 = Double.parseDouble(parts[1]);
            double x2 = Double.parseDouble(parts[2]);
            double y2 = Double.parseDouble(parts[3]);
            double d = Math.sqrt(Math.pow(x1-x2, 2) + Math.pow(y1-y2, 2));
            return new TermNumber(d);
        } catch (Exception e) {
            System.err.println("Errore matematica JSHOP2: " + e.getMessage());
            return new TermNumber(999.0);
        }
    }
}