/**
 * Name Surname:UTKU TERKAN
 * Student ID:  240446030
 * Date:        23/11/2026
 */
package lab_6_exercise_1;
public class BrowserHistory {
    private Stack backStack;
    private Stack forwardStack;
    private String currentPage;
    public BrowserHistory() {
        backStack = new Stack();
        forwardStack = new Stack();
        currentPage = null;
    }
    // Visit a new webpage
    public void visit(String url) {
        if (currentPage != null) {
            backStack.push(currentPage);
        }
        currentPage = url;
        // Clear the forward history
        clearStack(forwardStack);
        System.out.println("Visited: " + currentPage);
    }
    // Go to the previous webpage
    public void goBack() {
        if (backStack.isEmpty()) {
            System.out.println("Cannot go back!");
            return;
        }
        forwardStack.push(currentPage);
        currentPage = backStack.pop();
        System.out.println("Went back to: " + currentPage);
    }
    // Go to the next webpage
    public void goForward() {
        if (forwardStack.isEmpty()) {
            System.out.println("Cannot go forward!");
            return;
        }
        backStack.push(currentPage);
        currentPage = forwardStack.pop();
        System.out.println("Went forward to: " + currentPage);
    }
    // Display the current webpage
    public void displayCurrentPage() {
        if (currentPage == null) {
            System.out.println("No page is open.");
        } else {
            System.out.println("Current page: " + currentPage);
        }
    }
    // Remove all elements from the stack
    private void clearStack(Stack stack) {
        while (!stack.isEmpty()) {
            stack.pop();
        }
    }
    public void displayHistory() {
        System.out.println("\n========== BROWSER HISTORY ==========");
        System.out.println("Current page: " + currentPage);
        System.out.print("Back stack (top -> bottom): ");
        backStack.display();
        System.out.print("Forward stack (top -> bottom): ");
        forwardStack.display();
        System.out.println("=====================================");
    }
}
