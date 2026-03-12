import java.util.LinkedList;
import java.util.Queue;

class DsaPractice {
    public static void main(String[] args) {

        Queue<Integer> queue = new LinkedList<>();
queue.offer(5);  // Enqueue an element
queue.offer(10);
int frontElement = queue.peek();  // Peek at the front element (5)
System.out.println(frontElement);
System.out.println(queue.size());
queue.poll(); 
System.out.println(queue.size());
    }
}