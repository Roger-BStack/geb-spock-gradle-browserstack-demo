import geb.Page

class HyattAndazPage extends Page {
    static url = "https://www.google.com/search?q=hyatt+andaz"
    static at = { waitFor(120,5){!title.isEmpty()} }
}
