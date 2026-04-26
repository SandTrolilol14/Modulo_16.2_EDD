package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class InventoryPage {
    private WebDriver driver;

    // Localizadores
    private By cartBadge = By.className("shopping_cart_badge");

    // Constructor
    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    // Metodo generico para añadir cualquier producto usando su ID
    public void anadirProducto(String idBotonProducto) {
        driver.findElement(By.id(idBotonProducto)).click();
    }

    // Obtener numero de productos en el carrito
    public int obtenerNumeroProductosCarrito() {
        List<WebElement> badges = driver.findElements(cartBadge);
        if (badges.isEmpty()) {
            return 0; // Si no hay medalla, el carrito está a 0
        }
        return Integer.parseInt(badges.get(0).getText());
    }

    // Comprobar si un botón esperado aparece en pantalla
    public boolean botonApareceEnPantalla(String idBoton) {
        return driver.findElements(By.id(idBoton)).size() > 0;
    }
}
