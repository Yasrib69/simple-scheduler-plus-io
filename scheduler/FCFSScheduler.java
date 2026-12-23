/*
 * Name: Yasrib Yasir Farook
 * Course: COSC 461
 * Assignment: Simple Scheduler Simulation
 */
package scheduler;
/**
 * <p>Title: FCFSScheduler</p>
 * <p>Description: Component of the simulate operating system that encapsulates FCFS job scheduling.</p>
 * <p>Copyright: Copyright (c) 2015, 2004</p>
 * <p>Company: </p>
 * @author Matt Evett
 * @version 2.0
 */

import java.util.concurrent.ConcurrentLinkedQueue;

public class FCFSScheduler extends Scheduler {

  private final ConcurrentLinkedQueue<Job> readyQ = new ConcurrentLinkedQueue<Job>();
  private final ConcurrentLinkedQueue<Job> inputQ = new ConcurrentLinkedQueue<Job>();
  private boolean submissionsFinished = false;

  public synchronized void add(Job job) {
    readyQ.add(job);
    System.out.printf("%s submitted to the readyQ%n", job.getNameOf());
    notifyAll();
  }

  public synchronized void remove(Job job) {
    readyQ.remove(job);
  }

  public synchronized boolean hasJobsQueued() {
    return !readyQ.isEmpty() || !inputQ.isEmpty();
  }

  public synchronized void finishSubmissions() {
    submissionsFinished = true;
    notifyAll();
  }
    
 
  /**
   * If the ready queue is empty, return false.
   * Otherwise, start the next job in the queue, returning true.  If the queue is empty
   * return false.
   * Make the next job in the ready queue run. You should probably
   * invoke Thread.start() on it.
   */
  public synchronized boolean hasReadyJobs() {
    return !readyQ.isEmpty();
  }

  public synchronized void startIO() {
    inputQ.add(currentlyRunningJob);
    clearRunningJob();
  }

  public synchronized void finishIO(Job job) {
    inputQ.remove(job);
    readyQ.add(job);
    System.out.printf("%s completed IO and returned to the readyQ%n", job.getNameOf());
    notifyAll();
  }

  public boolean makeRun()
  {
    Job job = readyQ.poll();
    if (job == null) return false;
    currentlyRunningJob = job;
    System.out.printf("%s begins running%n", job.getNameOf());
    if (job.isAlive())
      job.getMyCondition().signal();
    else
      job.start();
    return true;
  }

  public void blockTilThereIsAJob() {
    synchronized (this) {
      while (readyQ.isEmpty() && (!submissionsFinished || !inputQ.isEmpty())) {
        try {
          wait();
        } catch (InterruptedException e) {
          Thread.currentThread().interrupt();
          return;
        }
      }
    }
  }
}
