import java.util.LinkedList;
import java.util.Queue;

public class Queues {
    public static void main(String[] args) {
//        Queue<String> q =new Queue<String>() {
//        } now this would not work since queue is an interface so for that look below:
        Queue<String> que =new LinkedList<String>();
        que.offer("Asad");
        que.offer("Zayn");
        que.offer("Saifal");
        System.out.println(que.isEmpty());
        System.out.println(que.size());
        System.out.println(que.contains("Asad"));
        System.out.println(que);
        //
        String peekString =que.peek();
        System.out.println(peekString);
        //
        System.out.println(que.poll());
        System.out.println(que);
        //diff b/n poll and element method is that poll would not throw exception error
    }
}
