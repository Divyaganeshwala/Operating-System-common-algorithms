package Osl456;

import java.util.concurrent.*;

class Reader extends Writer implements Runnable {
	String name;		//name of reader
	static Semaphore mutex = new Semaphore(1);		//semaphore for reader process
											//maximum 10 readers allowed to read
	
	Reader(String name) {
		this.name = name;
	}
	
	//get name of the current reader
	String getName() {
		return this.name;
	}
	
	public void run() {
		try {
			mutex.acquire();	//reader process acquires a lock
			readCount += 1;		//reader count is incremented
		}	catch (InterruptedException ie) {}
		
		//if it is the first reader, acquire writer's lock (do not allow writer to enter)
		if(readCount==1)	{		
			try {
				wrt.acquire();
			} catch(InterruptedException ie) {}
		}
		
		mutex.release();
		
		try {
			Thread.sleep(1000);
			System.out.println(this.name+" is reading...");	//performs reading operation
		} catch(InterruptedException ie) {}		
		
		try {
			mutex.acquire();	//acquire lock for decrementing readCount
			readCount--;	//decrement reader count
		} catch(InterruptedException ie) {}
		
		if(readCount==0) 	//if no readers are reading, release lock for writer processes
			wrt.release();
				
		System.out.println(this.getName()+" finished reading.");
		//release the lock after performing the operation
		mutex.release();	
	}
	
}

class Writer implements Runnable {
	public static Semaphore wrt = new Semaphore(1);	//only one writer allowed at a time
	public static int readCount;	//maintain count of reader processes

	String name;	//name of the writer process
	
	Writer() 
	{
		name = null;
	}

	Writer(String name) {
		this.name = name;
	}
		
	//get name of the current writer
	String getName() {
		return this.name;
	}
	
	public void run()	{
			try { 
				wrt.acquire();		//writer acquires the lock
				System.out.println(this.getName()+" is writing.\n");	//performs writing operation
			}	catch (InterruptedException ie) {} 
				
				wrt.release();		//releases the lock after operation is over
				System.out.println(this.getName()+" finished writing.\n");
	}

}

public class ReaderWriter {
	public static void main(String[] args) {
		Writer w1 = new Writer("Writer1");
		Writer w2 = new Writer("Writer2"); 
		Reader r1 = new Reader("Reader1");
		Reader r2 = new Reader("Reader2");
		Reader r3 = new Reader("Reader3");
		Reader r4 = new Reader("Reader4");
		
		Thread tw1 = new Thread(w1);
		Thread tw2 = new Thread(w2);
		Thread tr3 = new Thread(r1);
		Thread tr4 = new Thread(r2);
		Thread tr5 = new Thread(r3);
		Thread tr6 = new Thread(r4);
		
		tr3.start();
		tw1.start();
		tr4.start();
		tr5.start();
		tw2.start();
		tr6.start();
		
	}

}
