import java.util.PriorityQueue;
import java.util.Queue;

public class PriorityQueues {
    public static void main(String[] args) {
        Queue<String> pq = new PriorityQueue<String>();
        pq.offer("A");
        pq.offer("AB");
        pq.offer("BD");
        while (!pq.isEmpty()) {
            System.out.println(pq.poll());
        }
        System.out.println(pq);
    }
    }
