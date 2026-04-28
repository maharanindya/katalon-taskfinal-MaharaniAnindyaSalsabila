package com.helper
import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory
import io.appium.java_client.AppiumDriver
import org.openqa.selenium.By
import org.openqa.selenium.WebElement
import org.openqa.selenium.support.ui.ExpectedConditions
import org.openqa.selenium.support.ui.WebDriverWait
import java.time.Duration
import com.kms.katalon.core.util.KeywordUtil

public class ToastHelper {
    @Keyword
    def verifyToastText(String expectedText, int timeoutInSeconds) {
        AppiumDriver driver = MobileDriverFactory.getDriver()
        
        // Menunggu sampai elemen toast muncul berdasarkan class name Android
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds))
        
        try {
            WebElement toast = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//android.widget.Toast")))
            String actualText = toast.getText()
            
            KeywordUtil.logInfo("Toast terdeteksi: " + actualText)
            
            if (actualText.equals(expectedText)) {
                KeywordUtil.markPassed("Teks sesuai: " + expectedText)
                return true
            } else {
                KeywordUtil.markFailed("Teks tidak sesuai. Munculnya: " + actualText)
                return false
            }
        } catch (Exception e) {
            KeywordUtil.markFailed("Toast tidak ditemukan dalam waktu " + timeoutInSeconds + " detik")
            return false
        }
    }
}