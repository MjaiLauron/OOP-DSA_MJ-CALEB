package MIDTERM;

public class PrintReceipt {

    private printJob job;

    // Constructor
    public PrintReceipt(printJob job) {
        if (job == null) {
            throw new IllegalArgumentException(
                "Print job cannot be null."
            );
        }

        this.job = job;
    }

    // Generates a receipt for different types of print jobs
public String generateReceipt() {

    String receipt = "";

    receipt += "================================\n";
    receipt += "       PRINT JOB RECEIPT\n";
    receipt += "================================\n";
    receipt += "Job ID: " + job.getJobID() + "\n";
    receipt += "Customer: " + job.getCustomerName() + "\n";
    receipt += "Print Type: " + job.getPrintType() + "\n";
    receipt += "Copies: " + job.getCopies() + "\n";

    receipt += "--------------------------------\n";

    if (job instanceof PriorityPrintJob) {

        PriorityPrintJob priorityJob =
                (PriorityPrintJob) job;

        receipt += "Priority: "
                + priorityJob.getPriorityDescription() + "\n";

        receipt += "Job Status: "
                + priorityJob.getJobStatus() + "\n";

        receipt += String.format(
            "Printing Cost: PHP %.2f\n",
            job.getPrintingCost()
                    - priorityJob.getPriorityFee()
        );

        receipt += String.format(
            "Priority Fee: PHP %.2f\n",
            priorityJob.getPriorityFee()
        );

    } else {

        receipt += String.format(
            "Printing Cost: PHP %.2f\n",
            job.getPrintingCost()
        );
    }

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