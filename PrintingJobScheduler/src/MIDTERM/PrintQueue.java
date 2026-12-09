package MIDTERM;

public class PrintQueue {

    // Maximum number of waiting jobs
    private printJob[] jobs;

    // Queue positions and current number of jobs
    private int front;
    private int rear;
    private int count;
    // Search operation statistics
    private int totalSearches;
    private int successfulSearches;
    private int unsuccessfulSearches;

    // Constructor
    public PrintQueue() {
        jobs = new printJob[100];

        front = 0;
        rear = -1;
        count = 0;
    }

    // Adds a new print job to the queue
    public boolean addJob(printJob job) {

        // Check if the job is valid
        if (job == null) {
            return false;
        }
        // Check if the job ID already exists without changing search statistics
if (containsJob(job.getJobID())) {
    return false;
}

        // Check if the queue is full
        if (count == jobs.length) {
            return false;
        }

        // Move rear to the next position
        rear = (rear + 1) % jobs.length;

        // Store the new job
        jobs[rear] = job;

        // Increase the number of waiting jobs
        count++;

        return true;
    }

    // Processes and removes the first waiting print job
    public printJob processNextJob() {

        // Check if the queue is empty
        if (count == 0) {
            return null;
        }

        // Get the job at the front
        printJob processedJob = jobs[front];

        // Remove the processed job
        jobs[front] = null;

        // Move front to the next position
        front = (front + 1) % jobs.length;

        // Decrease the number of waiting jobs
        count--;

        return processedJob;
    }
    
    // Views the next waiting print job without removing it
    public printJob peekNextJob() {

    // Check if the queue is empty
    if (count == 0) {
        return null;
    }

    // Return the job at the front without removing it
    return jobs[front];
}
    
    // Returns the number of waiting print jobs
    public int getJobCount() {
        return count;
    }
    
    // Checks if the queue has no waiting print jobs
    public boolean isEmpty() {
        return count == 0;
    }
    
    // Checks if the queue has reached its maximum capacity
    public boolean isFull() {
        return count == jobs.length;
    }
    
    // Returns the remaining available spaces in the queue
    public int getAvailableCapacity() {
        return jobs.length - count;
    }
    
    // Returns all waiting print jobs in FIFO order
    public printJob[] getWaitingJobs() {

    // Create an array based on the number of waiting jobs
    printJob[] waitingJobs = new printJob[count];

    // Copy the jobs starting from the front of the queue
    for (int i = 0; i < count; i++) {
        int index = (front + i) % jobs.length;
        waitingJobs[i] = jobs[index];
    }

        return waitingJobs;
    }
    

public printJob searchJob(String jobID) {

    totalSearches++;

    if (jobID == null || jobID.trim().isEmpty()) {
        unsuccessfulSearches++;
        return null;
    }

    for (int i = 0; i < count; i++) {
        int index = (front + i) % jobs.length;

        if (jobs[index].getJobID().equalsIgnoreCase(jobID.trim())) {
            successfulSearches++;
            return jobs[index];
        }
    }

    unsuccessfulSearches++;
    return null;
}

// Returns total search operations
public int getTotalSearches() {
    return totalSearches;
}

// Returns successful searches
public int getSuccessfulSearches() {
    return successfulSearches;
}

// Returns unsuccessful searches
public int getUnsuccessfulSearches() {
    return unsuccessfulSearches;
}
    
    
    // Sorts waiting print jobs by Job ID using Insertion Sort
    public printJob[] insertionSortByJobID() {

        // Get a separate array of waiting jobs
        printJob[] sortedJobs = getWaitingJobs();

        // Perform Insertion Sort
        for (int i = 1; i < sortedJobs.length; i++) {

            printJob key = sortedJobs[i];
            int j = i - 1;

            // Move jobs with greater Job IDs one position ahead
            while (j >= 0 &&
                    sortedJobs[j].getJobID().compareToIgnoreCase(key.getJobID()) > 0) {

                sortedJobs[j + 1] = sortedJobs[j];
                j--;
            }

            // Insert the current job into its correct position
            sortedJobs[j + 1] = key;
        }

        return sortedJobs;
    }
        // Sorts waiting print jobs by printing cost using Selection Sort
    public printJob[] selectionSortByPrintingCost() {

        // Get a separate array of waiting jobs
        printJob[] sortedJobs = getWaitingJobs();

        // Perform Selection Sort
        for (int i = 0; i < sortedJobs.length - 1; i++) {

            int lowestCostIndex = i;

            for (int j = i + 1; j < sortedJobs.length; j++) {
                if (sortedJobs[j].getPrintingCost()
                        < sortedJobs[lowestCostIndex].getPrintingCost()) {
                    lowestCostIndex = j;
                }
            }

            // Swap jobs
            printJob temp = sortedJobs[i];
            sortedJobs[i] = sortedJobs[lowestCostIndex];
            sortedJobs[lowestCostIndex] = temp;
        }

        return sortedJobs;
    }
    
    
    // Sorts waiting print jobs by number of copies using Bubble Sort
    public printJob[] bubbleSortByCopies() {

        // Get a separate array of waiting jobs
        printJob[] sortedJobs = getWaitingJobs();

        // Perform Bubble Sort
        for (int i = 0; i < sortedJobs.length - 1; i++) {

            for (int j = 0; j < sortedJobs.length - 1 - i; j++) {

                if (sortedJobs[j].getCopies()
                        > sortedJobs[j + 1].getCopies()) {

                    // Swap jobs
                    printJob temp = sortedJobs[j];
                    sortedJobs[j] = sortedJobs[j + 1];
                    sortedJobs[j + 1] = temp;
                }
            }
        }

        return sortedJobs;
    }
    
    // Checks whether a job ID already exists
    // Checks whether a job ID already exists without recording a search
public boolean containsJob(String jobID) {

    if (jobID == null || jobID.trim().isEmpty()) {
        return false;
    }

    for (int i = 0; i < count; i++) {
        int index = (front + i) % jobs.length;

        if (jobs[index].getJobID().equalsIgnoreCase(jobID.trim())) {
            return true;
        }
    }

    return false;
}

    // Clears all waiting jobs from the queue
    public void clearQueue() {
        for (int i = 0; i < jobs.length; i++) {
            jobs[i] = null;
        }

        front = 0;
        rear = -1;
        count = 0;
    }

}