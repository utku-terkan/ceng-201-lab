/**
 * Name Surname:UTKU TERKAN
 * Student ID:  240446030
 * Date:        16/11/2026
 */
package lab_5_exercise_2;
public class BankDemo {
    public static void main(String[] args) {
        // Create a bank object
        Bank bank = new Bank();
        // Customers arrive at the bank
        bank.arrive("Ali");
        bank.arrive("Ayse");
        bank.arrive("Mehmet");
        bank.arrive("Zeynep");
        bank.arrive("Can");
        bank.displayStatus();
        // Complete Teller 2's transaction
        bank.completeTransaction(2);
        bank.displayStatus();
        // Complete Teller 1's transaction
        bank.completeTransaction(1);
        bank.displayStatus();
    }
}
