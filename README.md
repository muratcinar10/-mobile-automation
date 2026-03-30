# Mobile Automation Project

Bu proje, Appium kullanılarak ApiDemos uygulaması üzerinde hazırladığım mobil otomasyon çalışmasıdır. Projede uygulamanın açılışı, form elemanları ile etkileşim, scroll ile element bulma ve alert dialog doğrulaması yapılmaktadır.

## Kurulum

Projeyi Mac ortamında kurdum. Önce Java, Maven, Node.js, Appium, Android Studio ve Android SDK bileşenlerini hazırladım. Daha sonra Android emulator oluşturdum, ApiDemos APK dosyasını emulator’a yükledim ve Appium için gerekli `uiautomator2` driver kurulumunu tamamladım. Mobil otomasyon kodunu Java Maven projesi olarak oluşturdum.

## Çalıştırma

Testi çalıştırmadan önce Android emulator’ü açtım ve Appium server’ı başlattım. Daha sonra proje klasöründe gerekli Android ortam değişkenlerini tanımlayıp testi çalıştırdım.

Örnek çalıştırma komutu:

mvn clean compile exec:java -Dexec.mainClass=MobileTest

## Kapsam

Bu projede aşağıdaki mobil senaryolar yer almaktadır:

- Uygulama açılışının doğrulanması
- Form interaction
- Scroll ve navigation
- Alert dialog handling
