import geb.spock.GebSpec

class GebishOrgSpec extends GebSpec {

    def "Search BrowserStack on Google"() {
        when:
        to GebishOrgHomePage

        and:
        q = "BrowserStack"
        Thread.sleep(15000);

        then:
        Thread.sleep(15000);
        waitFor { at TheBookOfGebPage }
    }
}