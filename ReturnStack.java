public class ReturnStack {
    private StackNode top;

    // Push a returned book onto the stack.
    public void returnBook(Book book) {
        StackNode newNode = new StackNode(book);
        newNode.next = top;
        top = newNode;
    }

    // Pop and return the top book.
    public Book processReturn() {
        if (top == null) {
            System.out.println("Drop-box is empty");
            return null;
        }

        Book book = top.data;
        top = top.next;
        return book;
    }

    // View the top book without removing it.
    public Book peekTopReturn() {
        if (top == null) {
            return null;
        }

        return top.data;
    }
}
