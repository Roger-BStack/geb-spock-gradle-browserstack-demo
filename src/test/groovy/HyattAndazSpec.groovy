//import io.percy.selenium.Percy;
import geb.spock.GebSpec
import org.openqa.selenium.By
import org.openqa.selenium.JavascriptExecutor
import org.openqa.selenium.WebElement
import java.time.Duration

class HyattAndazSpec extends GebSpec {

//    public static Percy percy;

    def setup(){
//        percy = new Percy(driver);
    }

    void scrollToBottom(){
        String script = "async function sleep(ms) {\n" +
                "  return new Promise(resolve => setTimeout(resolve, ms));\n" +
                "}\n" +
                "\n" +
                "let scrollableElemSelector = 'html';\n" +
                "let scrollIncrement = 500;\n" +
                "let timeout = 500;\n" +
                "\n" +
                "let height = document.querySelector(scrollableElemSelector).scrollHeight;\n" +
                "\n" +
                "// scroll down by the specified amount until the bottom of the page is reached, \n" +
                "// pause shortly in between scrolls\n" +
                "let amountScrolled = 0;\n" +
                "\n" +
                "var callback = arguments[arguments.length - 1];\n" +
                "\n" +
                "(async function main() {\n" +
                "  while (amountScrolled < height) {\n" +
                "      await sleep(timeout).then(() => { \n" +
                "        document.querySelector(scrollableElemSelector).scrollTop += \n" +
                "        scrollIncrement; amountScrolled += scrollIncrement;});\n" +
                "  }\n" +
                "\n" +
                "  console.log(\"Amount Scrolled: \" + amountScrolled);\n" +
                "  callback(\"Async script finished!\");\n" +
                "})();";
        driver.manage().timeouts().setScriptTimeout(Duration.ofSeconds(20));
        ((JavascriptExecutor)driver).executeAsyncScript(script);
    }

    void scrollToTop(){
        String script = "const scrollToTop = () => {\n" +
                "    const c = document.documentElement.scrollTop || document.body.scrollTop;\n" +
                "    if (c > 0) {\n" +
                "      window.requestAnimationFrame(scrollToTop);\n" +
                "      window.scrollTo(0, c - c / 24);\n" +
                "    }\n" +
                "};\n" +
                "\n" +
                "scrollToTop();";
        ((JavascriptExecutor)driver).executeScript(script);
    }

    def "View Andaz by Hyatt"() {
        when:
        to HyattAndazPage

        and:
        Thread.sleep(2000);
        List<WebElement> closeBtns = driver.findElements(By.cssSelector("button.banner-close-button"));
        if(!closeBtns.isEmpty())
        {
            Thread.sleep(2000);
            closeBtns.get(0).click();
            println("Closed cookie prompt")
            Thread.sleep(2000);
        }

        and:
        scrollToBottom();
        Thread.sleep(1000);
        scrollToTop();
        Thread.sleep(2000);
//        percy.snapshot("View Andaz by Hyatt");

        then:
        waitFor { at HyattAndazPage }
    }
}
