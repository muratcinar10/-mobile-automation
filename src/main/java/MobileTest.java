import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.URI;
import java.time.Duration;

public class MobileTest {

    public static void main(String[] args) throws Exception {

        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setDeviceName("emulator-5554");
        options.setAppPackage("io.appium.android.apis");
        options.setAppActivity("io.appium.android.apis.ApiDemos");

        AndroidDriver driver = new AndroidDriver(
                new URI("http://127.0.0.1:4723").toURL(),
                options
        );

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            // 1. Uygulama capability'ler ile başlatıldı (oturum açık)

            // 2. US-MOB-01 — Uygulama açılışı: "API Demos" başlığı görünür olmalı
            WebElement title = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//android.widget.TextView[@text='API Demos']")));
            if (!title.isDisplayed()) {
                throw new AssertionError("API Demos başlığı görünür olmalı");
            }
            System.out.println("US-MOB-01 başarılı: API Demos başlığı görüntülendi.");

            // 3. US-MOB-02 — Gezinme: Views → Controls → 1. Light Theme
            wait.until(ExpectedConditions.elementToBeClickable(
                    AppiumBy.androidUIAutomator("new UiSelector().text(\"Views\")"))).click();
            Thread.sleep(500);

            wait.until(ExpectedConditions.elementToBeClickable(
                    AppiumBy.androidUIAutomator("new UiSelector().text(\"Controls\")"))).click();
            Thread.sleep(500);

            wait.until(ExpectedConditions.elementToBeClickable(
                    AppiumBy.androidUIAutomator("new UiSelector().text(\"1. Light Theme\")"))).click();
            Thread.sleep(500);

            // 4. Örnek metin gir
            WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.EditText\")")));
            input.clear();
            input.sendKeys("Hello Appium");
            System.out.println("Input alanına metin girildi.");

            // 5. Checkbox'ı değiştir ve durumun değiştiğini doğrula
            WebElement checkbox = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.CheckBox\")")));
            String before = checkbox.getAttribute("checked");
            if (before == null) {
                before = "false";
            }
            checkbox.click();
            Thread.sleep(500);
            String after = checkbox.getAttribute("checked");
            if (after == null) {
                after = "false";
            }
            if (before.equals(after)) {
                throw new AssertionError("Checkbox işaretlilik durumu tıklamadan sonra değişmeli (önce="
                        + before + ", sonra=" + after + ")");
            }
            System.out.println("Checkbox durumu başarıyla değiştirildi.");

            System.out.println("US-MOB-02 başarılı: Form etkileşimi tamamlandı.");

            // 6. US-MOB-03 — Views listesinde scroll, WebView detay ekranı
            driver.pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(500);
            driver.pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(500);
            System.out.println("Views listesine geri dönüldü, scroll için ekran hazır.");

            WebElement webViewRow = wait.until(ExpectedConditions.presenceOfElementLocated(
                    AppiumBy.androidUIAutomator(
                            "new UiScrollable(new UiSelector().scrollable(true))"
                                    + ".scrollIntoView(new UiSelector().textContains(\"WebView\"));")));
            webViewRow.click();
            Thread.sleep(1000);

            WebElement webView = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    AppiumBy.androidUIAutomator("new UiSelector().className(\"android.webkit.WebView\")")));
            if (!webView.isDisplayed()) {
                throw new AssertionError("WebView detay ekranında bir WebView görünmeli");
            }
            System.out.println("US-MOB-03 başarılı: Scroll ile hedef öğe bulundu ve detay ekranı açıldı.");

            // 7. US-MOB-04 — App > Alert Dialogs: dialog aç, OK'ye bas, kapanmayı doğrula
            driver.pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(500);
            driver.pressKey(new KeyEvent(AndroidKey.BACK));
            Thread.sleep(500);
            System.out.println("Alert akışı için ana API Demos menüsüne geri dönüldü.");

            wait.until(ExpectedConditions.elementToBeClickable(
                    AppiumBy.androidUIAutomator("new UiSelector().text(\"App\")"))).click();
            Thread.sleep(500);

            WebElement alertDialogs = wait.until(ExpectedConditions.elementToBeClickable(
                    AppiumBy.androidUIAutomator(
                            "new UiScrollable(new UiSelector().resourceId(\"android:id/list\"))"
                                    + ".scrollIntoView(new UiSelector().textContains(\"Alert Dialogs\"));")));
            alertDialogs.click();
            Thread.sleep(500);

            wait.until(ExpectedConditions.elementToBeClickable(
                    AppiumBy.androidUIAutomator(
                            "new UiSelector().text(\"OK Cancel dialog with a message\")"))).click();

            WebElement dialogOk = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.id("android:id/button1")));
            if (!dialogOk.isDisplayed()) {
                throw new AssertionError("Alert dialogda OK düğmesi görünmeli");
            }
            dialogOk.click();

            wait.until(ExpectedConditions.elementToBeClickable(
                    AppiumBy.androidUIAutomator(
                            "new UiSelector().text(\"OK Cancel dialog with a message\")")));
            System.out.println("US-MOB-04 başarılı: Alert dialog açıldı ve aksiyon doğrulandı.");
        } finally {
            driver.quit();
        }
    }
}
