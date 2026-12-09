
package MIDTERM;

public class PriorityPrintQueue {

    private PriorityPrintJob[] jobs;
    private int count;

    // Constructor
    public PriorityPrintQueue() {
        jobs = new PriorityPrintJob[100];
        count = 0;
    }

    // Add a job according to its priority
    public boolean addJob(PriorityPrintJob job) {

        if (count == jobs.length) {
            throw new IllegalStateException("Priority queue is full.");
        }

        if (job == null) {
            throw new IllegalArgumentException("Job cannot be empty.");
        }

        int position = count;

        while (position > 0
                && jobs[position - 1].getPriorityLevel()
                > job.getPriorityLevel()) {

            jobs[position] = jobs[position - 1];
            position--;
        }

        jobs[position] = job;
count++;

return true;
    }
    
    // View the next priority job without removing it
public PriorityPrintJob peekNextJob() {

    if (count == 0) {
        return null;
    }

    return jobs[0];
}
    
    // Process the highest-priority job
    public PriorityPrintJob processNextJob() {

        if (count == 0) {
            return null;
        }

        PriorityPrintJob nextJob = jobs[0];

        for (int i = 0; i < count - 1; i++) {
            jobs[i] = jobs[i + 1];
        }

        jobs[count - 1] = null;
        count--;

        return nextJob;
    }

    // Display all waiting priority jobs
    public void displayJobs() {

        if (count == 0) {
            System.out.println("No waiting priority jobs.");
            return;
        }

        for (int i = 0; i < count; i++) {
            System.out.println(
                    jobs[i].getJobID() + " - "
                    + jobs[i].getPriorityDescription()
            );
        }
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public int getCount() {
        return count;
    }

public boolean containsJob(String jobID) {
    for (int i = 0; i < count; i++) {
        if (jobs[i].getJobID().equalsIgnoreCase(jobID)) {
            return true;
        }
    }
    return false;
}
public PriorityPrintJob[] getWaitingJobs() {
    PriorityPrintJob[] waitingJobs = new PriorityPrintJob[count];

    for (int i = 0; i < count; i++) {
        waitingJobs[i] = jobs[i];
    }

    return waitingJobs;
}
// Clear all waiting priority jobs
public void clearQueue() {

    for (int i = 0; i < count; i++) {
        jobs[i] = null;
    }

    count = 0;
}
}

