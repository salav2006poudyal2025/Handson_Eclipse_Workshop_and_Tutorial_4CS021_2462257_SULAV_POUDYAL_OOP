//7.	Imagine a scenario where a printer is managing print jobs. Create a Queue to handle these print jobs. Implement the following operations:

package aajakoworkshop;
import java.util.LinkedList;
import java.util.Queue;
public class PrintQueueManager {
    public static void main(String[] args) {
        Queue<String> printQueue = new LinkedList<>();
        
        // Enqueue 
        printQueue.add("Document1");
        printQueue.add("Document2");
        printQueue.add("Document3");
        
        // Dequeue a print job from the front
        String printedJob = printQueue.poll();
        System.out.println("Dequeued (printed): " + printedJob);
        
        // Enqueue 
        printQueue.add("Document4");
        printQueue.add("Document5");
        
        // Peek at the next print job without removing it
        String nextJob = printQueue.peek();
        System.out.println("Next job to print (peek): " + nextJob);
        
        // Print the list of jobs in the queue
        System.out.println("Current print jobs in queue:");
        for (String job : printQueue) {
            System.out.println(job);
        }
    }
}
