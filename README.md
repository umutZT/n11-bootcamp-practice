Bu proje, Java'da Nesne Yönelimli Programlama (OOP) prensipleri ve **Reflection (Yansıma)** kütüphanesi kullanılarak geliştirilmiş dinamik bir ödeme yönetim sistemidir. 

Projenin temel amacı, **SOLID** prensiplerinden biri olan **Open/Closed Principle (Açık/Kapalı Prensibi)**'ni Reflection kullanarak en üst seviyede uygulamaktır.

## 🚀 Öne Çıkan Özellikler

* **Dinamik Sınıf Yükleme:** Yeni bir ödeme yöntemi eklendiğinde (örn: `CryptoPay`), ana kodda (`Main.java`) hiçbir değişiklik yapmaya gerek kalmadan sistem bu yöntemi otomatik olarak tanır.
* **Otomatik Yöntem Keşfi:** `PaymentService`, çalışma zamanında (runtime) projenin içindeki `.class` dosyalarını tarayarak `PaymentMethod` arayüzünü uygulayan sınıfları otomatik olarak bulur ve menüye ekler.
* **Sonsuz İşlem Döngüsü:** Sistem, kullanıcı hatalı bir giriş yapana kadar sürekli çalışacak şekilde tasarlanmıştır.
* **Reflection ile Nesne Üretimi:** Kullanıcıdan alınan metin verisi (`String`), Reflection kullanılarak gerçek bir nesneye (Object) dönüştürülür.

## 🛠️ Kullanılan Teknolojiler ve Prensipler

* **Dil:** Java
* **Mimariler:**
    * **Interface (Arayüz):** Tüm ödeme yöntemleri için ortak bir kontrat sağlar.
    * **Strategy Pattern:** Farklı ödeme algoritmalarının çalışma zamanında seçilmesini sağlar.
    * **Reflection API:** Sınıfları çalışma zamanında analiz etmek ve örneklemek için kullanılır.
* **Prensip:** Open/Closed Principle (Kod gelişime açık, değişime kapalıdır).

## 📂 Proje Yapısı

* `PaymentMethod.java`: Tüm ödeme yöntemlerinin uyması gereken arayüz.
* `PaymentService.java`: Ödeme yöntemlerini tarayan ve ödeme işlemini başlatan orkestra şefi.
* `Paypal.java`, `ApplePay.java`, `CreditCard.java`: `PaymentMethod` arayüzünü uygulayan somut sınıflar.
* `Main.java`: Kullanıcı etkileşimini ve döngüyü yöneten ana sınıf.

## ⚙️ Nasıl Çalışır?

1.  Program başladığında `PaymentService`, projenin çıktı klasörünü tarar.
2.  `PaymentMethod` arayüzünü implement eden sınıfları bulur ve isimlerini listeler.
3.  Kullanıcıdan bir yöntem adı ve harcama tutarı ister.
4.  Girilen isimden Reflection ile ilgili sınıf bulunur ve `pay()` metodu tetiklenir.
5.  Kullanıcı sistemde olmayan bir isim girene kadar döngü devam eder.

## 🆕 Yeni Ödeme Yöntemi Ekleme

Sisteme yeni bir yöntem eklemek için sadece yeni bir sınıf oluşturmanız yeterlidir:

```java
public class GooglePay implements PaymentMethod {
    @Override
    public String getMethodName() { return "Google Pay"; }
}
