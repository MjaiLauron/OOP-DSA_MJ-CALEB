
package MIDTERM;

public class PrintJobSorter {

    // Sort jobs alphabetically by customer name
    public void sortByCustomerName(printJob[] jobs, int count) {

        if (jobs == null) {
            throw new IllegalArgumentException("Job array cannot be null.");
        }

        if (count < 0 || count > jobs.length) {
            throw new IllegalArgumentException("Invalid job count.");
        }

        for (int i = 1; i < count; i++) {

            printJob currentJob = jobs[i];
            int j = i - 1;

            while (j >= 0
                    && jobs[j].getCustomerName()
                            .compareToIgnoreCase(currentJob.getCustomerName()) > 0) {

                jobs[j + 1] = jobs[j];
                j--;
            }

            jobs[j + 1] = currentJob;
        }
    }

    // Display sorted jobs
    public void displaySortedJobs(printJob[] jobs, int count) {

        for (int i = 0; i < count; i++) {

            System.out.println(
                    jobs[i].getCustomerName()
                    + " - " + jobs[i].getJobID()
            );
        }
    }
}
