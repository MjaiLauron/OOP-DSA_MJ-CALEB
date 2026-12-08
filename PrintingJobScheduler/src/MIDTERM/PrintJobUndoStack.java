
package MIDTERM;

public class PrintJobUndoStack {

    private printJob[] jobs;
    private int top;

    // Constructor
    public PrintJobUndoStack() {
        jobs = new printJob[100];
        top = -1;
    }

    // Push a newly added job
    public void push(printJob job) {

        if (job == null) {
            throw new IllegalArgumentException("Job cannot be empty.");
        }

        if (top == jobs.length - 1) {
            throw new IllegalStateException("Undo stack is full.");
        }

        jobs[++top] = job;
    }

    // Undo the most recently added job
    public printJob undoLastJob() {

        if (isEmpty()) {
            return null;
        }

        printJob removedJob = jobs[top];
        jobs[top] = null;
        top--;

        return removedJob;
    }

    // View the most recently added job
    public printJob peek() {

        if (isEmpty()) {
            return null;
        }

        return jobs[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public int getCount() {
        return top + 1;
    }
}
