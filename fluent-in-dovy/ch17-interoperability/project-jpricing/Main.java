import com.acme.pricing.Pricing;
import com.acme.pricing.PricingException;

public class Main {
    public static void main(String[] args) throws PricingException {
        System.out.println(Pricing.total(1200, 3));
        System.out.println(Pricing.total(1200, 10));
        try {
            Pricing.total(1200, 0);
        } catch (PricingException e) {
            System.out.println("refused: " + e.getMessage());
        }
    }
}
