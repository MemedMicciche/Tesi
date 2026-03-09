import JSHOP2.*;
public class Math_Distance implements Calculate {
    public Term call(List args) {
        try {
            // TRUCCO INFALLIBILE: Convertiamo la lista JSHOP2 in stringa (es. "(40.0 10.0 15.0 15.0)")
            String s = args.toString();
            // Ripuliamo da parentesi e virgole eventuali
            s = s.replace("(", "").replace(")", "").replace(",", "").trim();
            
            // Dividiamo in base agli spazi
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