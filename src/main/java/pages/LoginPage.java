package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private WebDriver driver;

    // Localizadores
    private By usernameField = By.id("user-name");
    private By passwordField = By.id("password");
    private By loginButton = By.id("login-button");
    private By errorMessage = By.cssSelector("h3[data-test='error']");

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Metodos de accion
    public void escribirUsuario(String user) {
        driver.findElement(usernameField).sendKeys(user);
    }

    public void escribirPassword(String pass) {
        driver.findElement(passwordField).sendKeys(pass);
    }

    public void pulsarBotonAcceso() {
        driver.findElement(loginButton).click();
    }

    // Metodo para realizar el login completo
    public void loginCompleto(String user, String pass) {
        escribirUsuario(user);
        escribirPassword(pass);
        pulsarBotonAcceso();
    }

    // Metodo para aserciones
    public boolean hayMensajeError() {
        return driver.findElements(errorMessage).size() > 0;
    }
}
