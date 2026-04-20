import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        PaymentService paymentService = new PaymentService();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("---- Ödeme Yöntemleri ----");
            // Yeni ödeme yöntemi eklendiğinde ekrana yazdırma kodunu değiştirmemize gerek kalmaması için reflection kullanan yazdırma fonksiyonu ekledim
            paymentService.printAllMethods();
            System.out.println("--------------------------");

            System.out.print("Lütfen kullanmak istediğiniz yöntemin adını aynen yazın: ");
            String className = scanner.next();

            System.out.print("Lütfen harcama tutarını girin: ");
            double amount = scanner.nextDouble();

            System.out.println("----------------------------------------");

            try {
                Class<?> cls = Class.forName(className);
                PaymentMethod paymentOption = (PaymentMethod) cls.getDeclaredConstructor().newInstance();
                paymentService.pay(amount, paymentOption);

            } catch (ClassNotFoundException e) {
                System.out.println("Hatalı Seçim: '" + className + "' adında bir ödeme yöntemi bulunamadı.");
                System.out.println("Sistem kapatılıyor.");
                break;

            } catch (Exception e) {
                System.out.println("Sistemde beklenmeyen bir hata oluştu.");
                break;
            }
        }
        scanner.close();
    }
}