import java.util.LinkedList;

public class LinkedListl {
    public static void main(String[] args) {
        LinkedList<String> ll = new LinkedList<String>();
        // Linked list could behave as stack also and could be queue also

        // Stack behavior
        ll.push("A");
        ll.push("B");
        ll.push("D");
        ll.push("E");
        ll.pop();
        System.out.println(ll);

        LinkedList<String> ll2 = new LinkedList<String>();
        // now as queue behavvior
        ll2.offer("A");
        ll2.offer("B");
        ll2.offer("D");
        ll2.offer("E");
        ll2.poll();
        System.out.println(ll2);
        //linked list speciality
        ll2.add(2,"C");
        ll2.remove("E");
        System.out.println(ll2);
        //
        ll2.addFirst("A");
        ll2.addLast("E");
        System.out.println(ll2.peekFirst());
        System.out.println(ll2.peekLast());
        String first =ll2.removeFirst();
        String last =ll2.removeLast();
        System.out.println(ll2);

    }
}
