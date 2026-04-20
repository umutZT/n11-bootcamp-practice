import java.io.File;
import java.net.URL;

public class PaymentService {

    public void pay(double amount, PaymentMethod paymentOption){
        System.out.println(amount + " TL " + paymentOption.getMethodName() + " ile ödeme yapıldı.\n\n");
    }

    public void printAllMethods() {
        try {
            URL resource = PaymentService.class.getResource("");
            File directory = new File(resource.toURI());

            for (File file : directory.listFiles()) {
                if (file.getName().endsWith(".class")) {
                    String className = file.getName().substring(0, file.getName().length() - 6);
                    Class<?> cls = Class.forName(className);

                    if (PaymentMethod.class.isAssignableFrom(cls) && !cls.isInterface()) {
                        System.out.println("- " + className);
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Ödeme yöntemleri aranırken bir sorun oluştu.");
        }
    }
}