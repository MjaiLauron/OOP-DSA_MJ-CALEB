
package MIDTERM;

public class Payment {

    // Private payment information
    private double amountDue;
    private double amountPaid;

    // Constructor
    public Payment(double amountDue, double amountPaid) {
        this.amountDue = amountDue;
        this.amountPaid = amountPaid;
    }
    
    // Check if the payment is sufficient
    public boolean isPaymentSufficient() {
        return amountPaid >= amountDue;
    }

    // Calculate the customer's change
    public double calculateChange() {
        if (isPaymentSufficient()) {
            return amountPaid - amountDue;
        }
        return 0;
    }

    // Get the amount due
    public double getAmountDue() {
        return amountDue;
    }

    // Get the amount paid
    public double getAmountPaid() {
        return amountPaid;
    }

}
