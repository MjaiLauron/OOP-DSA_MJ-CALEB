
package MIDTERM;

public class PriorityPrintJob extends printJob {

    private String printType;
    private int priorityLevel;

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
}
