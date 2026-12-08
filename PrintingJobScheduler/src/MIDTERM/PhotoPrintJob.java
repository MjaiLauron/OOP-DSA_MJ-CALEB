
package MIDTERM;

public class PhotoPrintJob extends printJob {

    // Constructor
    public PhotoPrintJob(String jobID, String customerName, int copies) {
        super(jobID, customerName, copies);
    }

    // Method specific to photo printing
    @Override
    public String getPrintType() {
        return "Photo";
    }
    
    // Returns a description specific to photo printing
    public String getPhotoDescription() {
        return getJobDescription()
                + "\nCategory: " + getJobCategory()
                + "\nPrinting Purpose: Photo Printing";
    }
    @Override
    public double getPrintingCost() {
        return getCopies() * 5.00;
    }
    
    // Returns a photo-specific printing cost summary
@Override
public String getPrintingCostSummary() {
    return "Print Type: " + getPrintType()
            + "\nNumber of Copies: " + getCopies()
            + "\nPrice per Copy: ₱5.00"
            + "\nTotal Cost: ₱" + String.format("%.2f", getPrintingCost());
}
}
