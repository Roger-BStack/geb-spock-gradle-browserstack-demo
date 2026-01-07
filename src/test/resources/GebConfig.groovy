/*
	This is the Geb configuration file.
	
	See: http://www.gebish.org/manual/current/configuration.html
*/

import io.github.bonigarcia.wdm.WebDriverManager

//import org.junit.Rule
//import org.junit.rules.TestName

import org.openqa.selenium.chrome.ChromeDriver
import org.openqa.selenium.chrome.ChromeOptions
import org.openqa.selenium.firefox.FirefoxDriver

def browserStackBrowser = System.getProperty("browser", "chrome") /*Set browser profile here */

println("Loading driver: " + browserStackBrowser)
switch(browserStackBrowser)
{
case "ff" :
driver = {
    println("Selected driver: ff")
    WebDriverManager.firefoxdriver().setup();
    new FirefoxDriver()
}
   break
case "chrome" :
driver = {
    println("Selected driver: chrome")
    WebDriverManager wdm =
            WebDriverManager.chromedriver();
    wdm.clearDriverCache().setup();
    String driverHome = wdm.getDownloadedDriverPath();
    println("ChromeDriver Path: " + driverHome);

    ChromeOptions options = new ChromeOptions(caps);
    options.addArguments("--no-sandbox");
    options.addArguments("--disable-setuid-sandbox");
    options.addArguments("--no-first-run");
    options.addArguments("--disable-blink-features=AutomationControlled");
    options.setExperimentalOption("excludeSwitches", Collections.singletonList("enable-automation"));
    new ChromeDriver(options);
}
    break
case "local" :
driver = {
    println("Selected driver: local")
    WebDriverManager.chromedriver().setup();
    ChromeOptions options = new ChromeOptions();
    options.addArguments("start-maximized");
    options.addArguments("disable-infobars");
    options.addArguments("--disable-extensions");

    new ChromeDriver(options);
}
    break
default:
    driver = {
        println("Selected driver: default")
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized");
        options.addArguments("disable-infobars");
        options.addArguments("--disable-extensions");

        new ChromeDriver(options);
    }
    break
}

baseUrl = "http://google.com"
