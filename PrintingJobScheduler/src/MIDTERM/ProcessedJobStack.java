
package MIDTERM;

public class ProcessedJobStack {

    private printJob[] jobs;
    private int top;

    public ProcessedJobStack() {
        jobs = new printJob[100];
        top = -1;
    }

    // Add a processed job to the top of the stack
    public boolean push(printJob job) {
        if (job == null || top == jobs.length - 1) {
            return false;
        }

        top++;
        jobs[top] = job;
        return true;
    }

    // Remove and return the most recently processed job
    public printJob pop() {
        if (isEmpty()) {
            return null;
        }

        printJob job = jobs[top];
        jobs[top] = null;
        top--;

        return job;
    }

    // View the most recently processed job
    public printJob peek() {
        if (isEmpty()) {
            return null;
        }

        return jobs[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public int getSize() {
        return top + 1;
    }

    // Return processed jobs from newest to oldest
    public printJob[] getProcessedJobs() {
        printJob[] result = new printJob[getSize()];

        for (int i = 0; i < result.length; i++) {
            result[i] = jobs[top - i];
        }

        return result;
    }
}
