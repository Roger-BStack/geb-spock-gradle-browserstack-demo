# Geb-Spock-BrowserStack with Maven and Gradle

[Geb](https://gebish.org) and Spock Integration with BrowserStack.

![BrowserStack Logo](https://d98b8t1nnulk5.cloudfront.net/production/images/layout/logo-header.png?1469004780)

## Setup

* Clone the repo
* Install dependencies `mvn compile`
* Update `GebConfig.groovy` file inside the `gebspock/src/test/resources` directory with your [BrowserStack Username and Access Key](https://www.browserstack.com/accounts/settings)
* Update `GebConfig.groovy` file inside the `gebspock/src/test/resources` directory with your browser profile by defining the [required capabilities](https://www.browserstack.com/automate/capabilities)
* Local Testing is turned OFF by Default in this repo and will require the BrowserStack Local Binary to be started before the test incase test is triggered locally, if turned on.
* To turn on Local Testing set capability `browserstack.local: true` in the browserprofile in GebConfig.groovy 

## Run tests using Maven
***See important API Key settings and details in **[Notes](#notes)** section below***

- To run a single test using Maven, run `mvn test -e -Dbrowser=<browser profile set in GebConfig.groovy> -P single`
- To run local tests using Maven, run `mvn test -e -Dbrowser=<browser profile set in GebConfig.groovy> -P local`
- To run parallel tests using Maven, run `mvn test -e -Dbrowser=<browser profile set in GebConfig.groovy> -P parallel`

 Understand how many parallel sessions you need by using our [Parallel Test Calculator](https://www.browserstack.com/automate/parallel-calculator?ref=github)

## Run tests using Gradle
***See important API Key settings and details in **[Notes](#notes)** section below***

- To run an Automate (Web/Functional) Test using Gradle, run `./gradlew clean chromeSampleTest`

## Notes
* You can view your Automate test results on the [BrowserStack Automate dashboard](https://www.browserstack.com/automate)
* You can view your Percy test results on the [BrowserStack Automate dashboard](https://www.browserstack.com/automate)
* You can export the environment variables for the Username and Access Key of your BrowserStack account

  ```
  export BROWSERSTACK_USERNAME=<browserstack-username>
  export BROWSERSTACK_ACCESS_KEY=<browserstack-access-key>
  export BROWSERSTACK_LOCAL=<true/false>
  export BROWSERSTACK_LOCAL_IDENTIFIER=<browserstack-local-identifier,eg:test123>
  ```
* You can also export the environment variables for the API Token of your Percy project

  ```
  export PERCY_TOKEN=<percy-project-token>
  ```
## Additional Resources
* [Customizing your tests on BrowserStack](https://www.browserstack.com/automate/capabilities)
* [Browsers & mobile devices for selenium testing on BrowserStack](https://www.browserstack.com/list-of-browsers-and-platforms?product=automate)
* [Using REST API to access information about your tests via the command-line interface](https://www.browserstack.com/automate/rest-api)
