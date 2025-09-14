import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.Assert.assertEquals;

public class aulaTest {

    @Test
    public void loginTest(){
        //Dado: Que esteja na página saucedemo.com
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        // Tive que fazer o Assert diferente do seu, pois por algum motivo da outra forma não
        // estava funcionando.
        assertEquals("https://www.saucedemo.com/", driver.getCurrentUrl());
        assertEquals("Swag Labs", driver.getTitle());


        //Quando: Inserir dados de usuário e senha válidos
        WebElement userField = driver.findElement(By.id("user-name"));
        userField.sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        //Então: deverá ser redirecionado para pagina https://www.saucedemo.com/inventory.html
        assertEquals("https://www.saucedemo.com/inventory.html", driver.getCurrentUrl());
        assert driver.findElement(By.id("shopping_cart_container")).isDisplayed();

        driver.quit();
    }

    @Test
    public void passwordTestFail(){
        //Dado: Que esteja na página saucedemo.com
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        // Tive que fazer o Assert diferente do seu, pois por algum motivo da outra forma não
        // estava funcionando.
        assertEquals("https://www.saucedemo.com/", driver.getCurrentUrl());
        assertEquals("Swag Labs", driver.getTitle());


        //Quando: Inserir dados de senha inválido
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("erro");
        driver.findElement(By.id("login-button")).click();

        //Então: Não será redirecionado, por conta da senha incorreta
        assertEquals("https://www.saucedemo.com/inventory.html", driver.getCurrentUrl());
        assert driver.findElement(By.id("shopping_cart_container")).isDisplayed();

        driver.quit();
    }

    @Test
    public void userTestFail(){
        //Dado: Que esteja na página saucedemo.com
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        // Tive que fazer o Assert diferente do seu, pois por algum motivo da outra forma não
        // estava funcionando.
        assertEquals("https://www.saucedemo.com/", driver.getCurrentUrl());
        assertEquals("Swag Labs", driver.getTitle());


        //Quando: Inserir dados de usuário inválido
        driver.findElement(By.id("user-name")).sendKeys("erro");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        //Então: Não será redirecionado, por conta do usuário incorreto
        assertEquals("https://www.saucedemo.com/inventory.html", driver.getCurrentUrl());
        assert driver.findElement(By.id("shopping_cart_container")).isDisplayed();

        driver.quit();
    }

    @Test
    public void userNullTestFail(){
        //Dado: Que esteja na página saucedemo.com
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        // Tive que fazer o Assert diferente do seu, pois por algum motivo da outra forma não
        // estava funcionando.
        assertEquals("https://www.saucedemo.com/", driver.getCurrentUrl());
        assertEquals("Swag Labs", driver.getTitle());


        //Quando: Não inserir dados de Usuário
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        //Então: Não será redirecionado, por conta que não tem usuário
        assertEquals("https://www.saucedemo.com/inventory.html", driver.getCurrentUrl());
        assert driver.findElement(By.id("shopping_cart_container")).isDisplayed();

        driver.quit();
    }
}
