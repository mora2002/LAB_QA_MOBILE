package com.nttdata.screens;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SauceCatalogScreen extends PageObject {

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/productTV")
    private WebElement lblProductTitle;

    public boolean validarPantallaInicial() {
        waitFor(ExpectedConditions.visibilityOf(lblProductTitle));
        return lblProductTitle.isDisplayed();
    }

    public void seleccionarProducto(String nombreProducto) {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(15));
        By tituloLocator = By.id("com.saucelabs.mydemoapp.android:id/titleTV");
        By imagenLocator = By.id("com.saucelabs.mydemoapp.android:id/productIV");
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(tituloLocator));

        for (int intento = 0; intento < 4; intento++) {
            List<WebElement> titulos = getDriver().findElements(tituloLocator);
            List<WebElement> imagenes = getDriver().findElements(imagenLocator);
            for (int i = 0; i < titulos.size(); i++) {
                try {
                    if (titulos.get(i).getText().trim().equalsIgnoreCase(nombreProducto.trim())) {
                        if (i < imagenes.size()) {
                            imagenes.get(i).click();
                        } else {
                            titulos.get(i).click();
                        }
                        return;
                    }
                } catch (Exception ignored) {}
            }

            Map<String, Object> args = new HashMap<>();
            args.put("left", 100);
            args.put("top", 800);
            args.put("width", 800);
            args.put("height", 800);
            args.put("direction", "down");
            args.put("percent", 0.5);
            ((AndroidDriver) getDriver()).executeScript("mobile: scrollGesture", args);
            try { Thread.sleep(800); } catch (InterruptedException ignored) {}
        }
        throw new AssertionError("Producto no encontrado: " + nombreProducto);
    }

    public void agregarUnidades(int unidades) {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(15));
        By cartBtLocator = By.id("com.saucelabs.mydemoapp.android:id/cartBt");
        wait.until(ExpectedConditions.presenceOfElementLocated(cartBtLocator));
        if (unidades > 1) {
            By plusLocator = By.id("com.saucelabs.mydemoapp.android:id/plusIV");
            for (int i = 1; i < unidades; i++) {
                getDriver().findElement(plusLocator).click();
                try { Thread.sleep(400); } catch (InterruptedException ignored) {}
            }
        }
    }

    public void clickAddToCart() {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(15));
        By locator = By.id("com.saucelabs.mydemoapp.android:id/cartBt");
        wait.until(ExpectedConditions.elementToBeClickable(locator));
        getDriver().findElement(locator).click();
    }

    public void clickCart() {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
        By cartIconLocator = By.id("com.saucelabs.mydemoapp.android:id/cartIV");
        wait.until(ExpectedConditions.elementToBeClickable(cartIconLocator));
        getDriver().findElement(cartIconLocator).click();
    }

    public int getCartCount() {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
        By badgeLocator = By.id("com.saucelabs.mydemoapp.android:id/cartTV");
        wait.until(ExpectedConditions.visibilityOfElementLocated(badgeLocator));
        return Integer.parseInt(getDriver().findElement(badgeLocator).getText().trim());
    }
}