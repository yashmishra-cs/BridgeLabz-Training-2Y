public class ReservationQueue {
    private QueueNode front;
    private QueueNode rear;

    // Add a student at the rear of the queue.
    public void joinWaitlist(String studentName) {
        QueueNode newNode = new QueueNode(studentName);

        if (rear == null) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
    }

    // Remove and return the student at the front.
    public String allocateBook() {
        if (front == null) {
            return null;
        }

        String studentName = front.studentName;
        front = front.next;

        if (front == null) {
            rear = null;
        }

        return studentName;
    }

    // Display the waitlist from front to rear.
    public void displayWaitlist() {
        QueueNode current = front;

        System.out.print("Current Waitlist: ");
        if (current == null) {
            System.out.println("Empty");
            return;
        }

        while (current != null) {
            System.out.print(current.studentName);
            if (current.next != null) {
                System.out.print(" -> ");
            }
            current = current.next;
        }

        System.out.println();
    }
}
