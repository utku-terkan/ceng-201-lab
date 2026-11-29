/**
 * Name Surname:UTKU TERKAN
 * Student ID:  240446030
 * Date:        16/11/2026
 */
package lab_5_exercise_2;
public class Bank {
    private String[] tellers;
    private Queue waitingQueue;
    public Bank() {
        tellers = new String[3];
        waitingQueue = new Queue();
    }
    // Handle customer arrivals
    public void arrive(String customerName) {
        System.out.println("Customer " + customerName + " arrived.");
        // Find an available teller
        for (int i = 0; i < tellers.length; i++) {
            if (tellers[i] == null) {
                tellers[i] = customerName;
                System.out.println(customerName
                        + " is assigned to Teller " + (i + 1) + ".");
                System.out.println();
                return;
            }
        }
        // Add the customer to the waiting queue
        System.out.println("All tellers are busy.");
        waitingQueue.enqueue(customerName);
        System.out.println(customerName + " joins the waiting queue.");
        System.out.println();
    }
    // Complete a customer's transaction
    public void completeTransaction(int tellerNumber) {
        if (tellerNumber < 1 || tellerNumber > 3) {
            System.out.println("Invalid teller number!");
            return;
        }
        int index = tellerNumber - 1;
        if (tellers[index] == null) {
            System.out.println("Teller " + tellerNumber
                    + " is already available.");
            return;
        }
        System.out.println("Teller " + tellerNumber
                + " completed " + tellers[index] + "'s transaction.");
        // Make the teller available
        tellers[index] = null;
        assignNextCustomer(tellerNumber);
    }
    // Assign the next waiting customer
    public void assignNextCustomer(int tellerNumber) {
        if (tellerNumber < 1 || tellerNumber > 3) {
            return;
        }
        if (tellers[tellerNumber - 1] == null
                && !waitingQueue.isEmpty()) {
            String nextCustomer = waitingQueue.dequeue();
            tellers[tellerNumber - 1] = nextCustomer;
            System.out.println(nextCustomer
                    + " is assigned to Teller " + tellerNumber + ".");
        }
    }
    public void displayStatus() {
        System.out.println("\n---------- BANK STATUS ----------");
        // Display all tellers
        for (int i = 0; i < tellers.length; i++) {
            System.out.print("Teller " + (i + 1) + ": ");
            if (tellers[i] == null) {
                System.out.println("Available");
            } else {
                System.out.println(tellers[i]);
            }
        }
        // Display the waiting queue
        System.out.print("Waiting Queue: ");
        waitingQueue.display();
        System.out.println("---------------------------------");
    }
}
