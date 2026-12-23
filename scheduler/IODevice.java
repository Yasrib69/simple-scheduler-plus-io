package scheduler;
/*
 * Name: Yasrib Yasir Farook
 * Course: COSC 461
 * Assignment: Simple Scheduler Simulation
 */
class IODevice extends Thread {
  private final Job job;
  private final int milliseconds;
  private final Scheduler scheduler;

  public IODevice(Job job, int milliseconds, Scheduler scheduler) {
    super("IOTimer for " + job.getNameOf());
    this.job = job;
    this.milliseconds = milliseconds;
    this.scheduler = scheduler;
  }

  public void run() {
    try {
      sleep(milliseconds);
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    }
    scheduler.finishIO(job);
  }
}
