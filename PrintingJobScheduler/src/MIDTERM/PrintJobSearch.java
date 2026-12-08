
package MIDTERM;

public class PrintJobSearch {

    private int comparisonCount;

    public PrintJobSearch() {
        comparisonCount = 0;
    }

    // Search jobs using linear search
    public printJob searchByJobID(printJob[] jobs, int count, String jobID) {

        comparisonCount = 0;

        if (jobs == null || jobID == null
                || count < 0 || count > jobs.length) {
            return null;
        }

        for (int i = 0; i < count; i++) {

            comparisonCount++;

            if (jobs[i] != null
                    && jobs[i].getJobID().equalsIgnoreCase(jobID)) {
                return jobs[i];
            }
        }

        return null;
    }

    public int getComparisonCount() {
        return comparisonCount;
    }
    public static void main(String[] args) {

    printJob[] jobs = new printJob[4];

    jobs[0] = new DocumentPrintJob("DOC-001", "Anna", 10);
    jobs[1] = new PhotoPrintJob("PHO-001", "Mark", 5);
    jobs[2] = new DocumentPrintJob("DOC-002", "Zara", 20);
    jobs[3] = new PhotoPrintJob("PHO-002", "John", 8);

    PrintJobSearch search = new PrintJobSearch();

    printJob result = search.searchByJobID(jobs, 4, "DOC-002");

    if (result != null) {
        System.out.println("Job Found: " + result.getJobID());
        System.out.println("Customer: " + result.getCustomerName());
    } else {
        System.out.println("Job not found.");
    }

    System.out.println("Total Comparisons: "
            + search.getComparisonCount());
}
}
