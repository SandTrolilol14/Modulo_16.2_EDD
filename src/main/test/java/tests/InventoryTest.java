package tests;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.LoginPage;
import pages.InventoryPage;
import java.time.Duration;

public class InventoryTest {
    private WebDriver driver;
    private LoginPage loginPage;
    private InventoryPage inventoryPage;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
        loginPage = new LoginPage(driver);
        inventoryPage = new InventoryPage(driver);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void anadirUnProductoAlCarrito() {
        loginPage.loginCompleto("standard_user", "secret_sauce");
        inventoryPage.anadirProducto("add-to-cart-sauce-labs-backpack");

        assertEquals(1, inventoryPage.obtenerNumeroProductosCarrito(),
                "El contador del carrito debería mostrar exactamente 1");
    }

    @Test
    public void anadirDosProductosAlCarrito() {
        loginPage.loginCompleto("standard_user", "secret_sauce");
        inventoryPage.anadirProducto("add-to-cart-sauce-labs-backpack");
        inventoryPage.anadirProducto("add-to-cart-sauce-labs-bike-light");

        assertEquals(2, inventoryPage.obtenerNumeroProductosCarrito(),
                "El contador del carrito debería mostrar 2 tras añadir dos productos");
    }

    @Test
    public void botonCambiaTrasAnadirProducto() {
        loginPage.loginCompleto("standard_user", "secret_sauce");
        inventoryPage.anadirProducto("add-to-cart-sauce-labs-backpack");

        // Al añadir, el id del boton cambia a "remove-sauce-labs-backpack"
        assertTrue(inventoryPage.botonApareceEnPantalla("remove-sauce-labs-backpack"),
                "El botón debería haber cambiado de 'Add to cart' a 'Remove'");
    }
}
