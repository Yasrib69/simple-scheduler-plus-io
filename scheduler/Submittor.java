/*
 * Name: Yasrib Yasir Farook
 * Course: COSC 461
 * Assignment: Simple Scheduler Simulation
 */
package scheduler;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.StringTokenizer;

/**
 * <p>Title: Submittor</p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2015, 2004 by Matt Evett</p>
 * <p>Company: </p>
 * @author Matt Evett
 * @version 2.0
 * extends Thread: should submit new jobs to a SystemSimulator from time to time.
 * It will run at a higher priority than any Jobs, but lower than the SystemSimulator.
 */

class Submittor extends Thread {
  //three items needed to create processes in the system
  private final SystemSimulator mySystem; // operating system
  private final WorkFactory myWorkCreator; // job creator
  private final ArrayList<String> myJobDescs; // list of job descriptions
  
  private StringTokenizer st; // tokenizer used to parse string
  
  /**
   * @param jobDescriptions  = an array of Strings, each a line from the input file.  The syntax of this
   * string will vary depending on the type of scheduler we are implementing.  For every type of scheduler
   * the first token will be the name of a job/process and the second token will be an integer representing
   * the number of msecs before this job should be submitted to the OS.  For a FCFS scheduler the remainder 
   * of the string will consist of a single token, an integer equal to the length of the simulated CPU 
   * burst in msec.
   * @param s = The kernel simulator
   * @param progenitor = a factory for creating JobWorkable objects that will be embedded in the Job.
   */
  public Submittor(ArrayList<String> jobDescriptions, SystemSimulator s, WorkFactory progenitor) {
	  // Each element of jobDescriptions is a String consisting of two words: a job number/name and
    // a CPU burst duration in milliseconds.  You can use a StringTokenizer object
    // (import java.util.StringTokenizer;) to access these values separately.
	  super("Submittor");
    myJobDescs = jobDescriptions;
    mySystem = s;
    myWorkCreator = progenitor;
  }
  
  /*
   * Sleeps for a bit, creates work to be accomplished in a Job and
   * submits this and a description of the work to its system simulator, and repeats. 
   * See my boilerplate code, Submittor.java.
   */
  public void run() {
    // iterate through jobs strings, parse the string, create jobs and add to operating system.
    for (String jobDesc : myJobDescs) {
    	String id; // ID/name of the Job (simulated process) 
    	int delay; // msec delay until this Job is submitted to the kernel
    	LinkedList<Integer> burstDescription = new LinkedList<Integer>();

    	st = new StringTokenizer(jobDesc);
    	id = st.nextToken();
    	delay = Integer.parseInt(st.nextToken());
    	while (st.hasMoreTokens())
        burstDescription.add(Integer.parseInt(st.nextToken()));
    	try {
    		sleep( delay ); // wait until submission
    	}
    	catch (InterruptedException e) {
    		System.err.println("Submittor should never be interrupted");
    		e.printStackTrace();
    	}
    	// create job and add it to the Operating System
    	mySystem.AddNewProcess(id, burstDescription, myWorkCreator.createWork());
    }
    mySystem.noMoreJobsToSubmit(); // let system know that no more jobs are coming
  }

}