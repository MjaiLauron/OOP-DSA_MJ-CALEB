package MIDTERM;

public class PrintReceipt {

    private PriorityPrintJob job;

    // Constructor
    public PrintReceipt(PriorityPrintJob job) {
        if (job == null) {
            throw new IllegalArgumentException(
                "Print job cannot be null."
            );
        }

        this.job = job;
    }

    // Generates the receipt
    public String generateReceipt() {

        String receipt = "";

        receipt += "================================\n";
        receipt += "       PRINT JOB RECEIPT\n";
        receipt += "================================\n";
        receipt += "Job ID: " + job.getJobID() + "\n";
        receipt += "Customer: " + job.getCustomerName() + "\n";
        receipt += "Print Type: " + job.getPrintType() + "\n";
        receipt += "Copies: " + job.getCopies() + "\n";
        receipt += "Priority: " + job.getPriorityDescription() + "\n";
        receipt += "Job Status: " + job.getJobStatus() + "\n";
        receipt += "--------------------------------\n";

        receipt += String.format(
            "Printing Cost: PHP %.2f\n",
            job.getPrintingCost() - job.getPriorityFee()
        );

        receipt += String.format(
            "Priority Fee: PHP %.2f\n",
            job.getPriorityFee()
        );

        receipt += "--------------------------------\n";

        receipt += String.format(
            "TOTAL AMOUNT: PHP %.2f\n",
            job.getPrintingCost()
        );

        receipt += "================================\n";
        receipt += "       Thank you!\n";
        receipt += "================================\n";

        return receipt;
    }
}