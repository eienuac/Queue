public class Main {
    public static void main(String[] args) {
        Queue qA = new Queue();
        Queue qB = new Queue();
        Queue qC = new Queue();

        System.out.println("--- 1. ADD QUEUE (Enqueue) ---");
        qA.enqueue(10);
        qA.enqueue(20);
        qA.enqueue(30);

        qB.enqueue(10);
        qB.enqueue(20);
        qB.enqueue(30);

        qC.enqueue(10);
        qC.enqueue(30);
        qC.enqueue(20);

        qA.display();
        qB.display();
        qC.display();

        System.out.println();
        System.out.println("--- 2. QUEUE COMPARISON ---");
        System.out.println("is qA and qB the same? " + qA.areEqual(qA, qB));
        System.out.println("is qA and qC the same? " + qA.areEqual(qA, qC));

        qC.enqueue(40);
        System.out.println("New Size of qC size: ");
    }
}
