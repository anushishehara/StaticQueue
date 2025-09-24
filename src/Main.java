public class Main {
    public static void main(String[] args) {
        Queue q = new Queue(5);
        q.enqueue(10);
        q.enqueue(20);
        q.display();
        q.enqueue(30);
        q.display();
        q.dequeue();
        q.display();
    }
}
