/*
 * Name: Yasrib Yasir Farook
 * Course: COSC 461
 * Assignment: Simple Scheduler Simulation
 */
package scheduler;
public class SampleJobWork implements JobWorkable {
    private final int number;

    public SampleJobWork(int number) {
        this.number = number;
    }

    public void doWork() {
        System.out.printf("Job %d working%n", number);
    }
}
