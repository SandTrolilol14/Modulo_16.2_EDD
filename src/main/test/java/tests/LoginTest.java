package tests;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.LoginPage;
import java.time.Duration;

public class LoginTest {
    private WebDriver driver;
    private LoginPage loginPage;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver(); // Usa ChromeDriver, asegúrate de tener las dependencias de Selenium
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
        loginPage = new LoginPage(driver);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void loginCorrecto() {
        loginPage.loginCompleto("standard_user", "secret_sauce");
        assertTrue(driver.getCurrentUrl().contains("inventory"),
                "La URL tras iniciar sesión debería contener la palabra 'inventory'");
    }

    @Test
    public void loginIncorrecto() {
        loginPage.loginCompleto("standard_user", "contrasena_falsa");
        assertTrue(loginPage.hayMensajeError(),
                "Debería aparecer un mensaje de error al usar una contraseña incorrecta");
    }
}
