/**
 * Name Surname:UTKU TERKAN
 * Student ID:  240446030
 * Date:        23/11/2026
 */
package lab_6_exercise_1;
public class BrowserDemo {
    public static void main(String[] args) {
        BrowserHistory browser = new BrowserHistory();
        // Visit the first two webpages
        browser.visit("google.com");
        browser.visit("youtube.com");
        browser.goBack();
        // Visit a new webpage
        browser.visit("Facebook.com");
        browser.goBack();
        browser.goForward();
        browser.visit("stackoverflow.com");
        // Display the current page and history
        browser.displayCurrentPage();
        browser.displayHistory();
    }
}
