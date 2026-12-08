
package MIDTERM;

public class CompletedJobList {

    // Node for the linked list
    private class Node {
        printJob job;
        Node next;

        Node(printJob job) {
            this.job = job;
            this.next = null;
        }
    }

    private Node head;
    private int count;

    // Constructor
    public CompletedJobList() {
        head = null;
        count = 0;
    }

    // Add a completed job
    public void addCompletedJob(printJob job) {

        if (job == null) {
            throw new IllegalArgumentException("Job cannot be empty.");
        }

        Node newNode = new Node(job);

        if (head == null) {
            head = newNode;
        } else {
            Node current = head;

            while (current.next != null) {
                current = current.next;
            }

            current.next = newNode;
        }

        count++;
    }

    // Display completed jobs
    public void displayCompletedJobs() {

        if (head == null) {
            System.out.println("No completed jobs.");
            return;
        }

        Node current = head;

        while (current != null) {
            System.out.println(
                    current.job.getJobID() + " - "
                    + current.job.getCustomerName()
            );

            current = current.next;
        }
    }

    // Search completed jobs by Job ID
    public printJob searchCompletedJob(String jobID) {

        Node current = head;

        while (current != null) {

            if (current.job.getJobID().equalsIgnoreCase(jobID)) {
                return current.job;
            }

            current = current.next;
        }

        return null;
    }

    public int getCount() {
        return count;
    }

    public boolean isEmpty() {
        return head == null;
    }
}
