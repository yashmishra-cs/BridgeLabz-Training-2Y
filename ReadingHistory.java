public class ReadingHistory {
    private HistoryNode head;
    private HistoryNode tail;

    // Add a viewed book at the end in O(1) time.
    public void addHistory(Book book) {
        HistoryNode newNode = new HistoryNode(book);

        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    // Delete a book from history using its ID.
    public boolean removeHistory(int bookId) {
        HistoryNode current = head;

        while (current != null) {
            if (current.data.bookId == bookId) {
                if (current == head) {
                    head = current.next;
                }

                if (current == tail) {
                    tail = current.prev;
                }

                if (current.prev != null) {
                    current.prev.next = current.next;
                }

                if (current.next != null) {
                    current.next.prev = current.prev;
                }

                return true;
            }

            current = current.next;
        }

        return false;
    }

    // Display from oldest to newest.
    public void displayForward() {
        HistoryNode current = head;

        System.out.print("History (Forward): ");
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) {
                System.out.print(" <-> ");
            }
            current = current.next;
        }
        System.out.println();
    }

    // Display from newest to oldest.
    public void displayBackward() {
        HistoryNode current = tail;

        System.out.print("History (Backward): ");
        while (current != null) {
            System.out.print(current.data);
            if (current.prev != null) {
                System.out.print(" <-> ");
            }
            current = current.prev;
        }
        System.out.println();
    }
}
