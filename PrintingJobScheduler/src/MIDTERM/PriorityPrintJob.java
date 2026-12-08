
package MIDTERM;

public class PriorityPrintJob extends printJob {

    private String printType;
    private int priorityLevel;
    private String jobStatus = "Waiting";

    // Constructor
    public PriorityPrintJob(String jobID, String customerName,
                            int copies, String printType,
                            int priorityLevel) {

        super(jobID, customerName, copies);

        if (!printType.equals("Document")
                && !printType.equals("Photo")) {
            throw new IllegalArgumentException(
                "Invalid print type."
            );
        }

        if (priorityLevel < 1 || priorityLevel > 3) {
            throw new IllegalArgumentException(
                "Priority level must be between 1 and 3."
            );
        }

        this.printType = printType;
        this.priorityLevel = priorityLevel;
    }

    // Returns the original print type
    @Override
    public String getPrintType() {
        return printType;
    }

    // Returns the priority level
    public int getPriorityLevel() {
        return priorityLevel;
    }

    // Returns the priority description
    public String getPriorityDescription() {
        if (priorityLevel == 1) {
            return "High Priority";
        } else if (priorityLevel == 2) {
            return "Medium Priority";
        } else {
            return "Low Priority";
        }
    }
    // Returns the additional fee based on priority level
public double getPriorityFee() {
    if (priorityLevel == 1) {
        return 20.00;
    } else if (priorityLevel == 2) {
        return 10.00;
    } else {
        return 0.00;
    }
}

// Calculates the total printing cost with priority fee
@Override
public double getPrintingCost() {
    double printingCost;

    if (printType.equals("Document")) {
        printingCost = getCopies() * 3.00;
    } else {
        printingCost = getCopies() * 5.00;
    }

    return printingCost + getPriorityFee();
}
// Returns the current job status
public String getJobStatus() {
    return jobStatus;
}

// Updates the job status
public void setJobStatus(String jobStatus) {

    if (jobStatus == null) {
        throw new IllegalArgumentException(
            "Job status cannot be empty."
        );
    }

    if (!jobStatus.equals("Waiting")
            && !jobStatus.equals("Printing")
            && !jobStatus.equals("Completed")) {
        throw new IllegalArgumentException(
            "Invalid job status."
        );
    }

    this.jobStatus = jobStatus;
}

// Checks if the job is already completed
public boolean isCompleted() {
    return jobStatus.equals("Completed");
}
}
