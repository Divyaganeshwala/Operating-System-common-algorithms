package Osl456;

import java.util.*;

class FCFS456 {

	static Scanner sc = new Scanner(System.in);

	static class Node implements Comparable<Node> {

		String processName;
		int AT;
		int BT;
		int CT;
		int TAT;
		int WT;

		public Node(String processName, int AT, int BT) {

			this.processName = processName;
			this.AT = AT;
			this.BT = BT;

		}

		public int compareTo(Node n1) {
			return this.AT - n1.AT;
		}

	}

	static PriorityQueue<Node> pq = new PriorityQueue<>();

	static int CT = 0;
	static void processing() {

		Stack<Node> tempProcessStack = new Stack<>();

		while (!pq.isEmpty()) {

			Node top = pq.remove();
			System.out.print(top.processName+"| ");
			
			//processing
			top.CT = CT + top.BT;
			top.TAT = top.CT - top.AT;
			top.WT = top.TAT - top.BT;

			CT = CT + top.CT;
			//remove and store resp. process in stack DS
			tempProcessStack.push(top);

		}
		
		//Add processes back to priorityQueue (ready queue)
		while(!tempProcessStack.isEmpty()) {
		pq.add(tempProcessStack.pop());
		}

	}

	static void createProcess() {

		boolean repeat = true;
		while (repeat) {

//input processName
			System.out.println("Enter process name: ");
			String processName = sc.next();

//input arrivalTime
			System.out.println("Enter arrival time: ");
			int AT = sc.nextInt();

//input burstTime
			System.out.println("Enter burst time: ");
			int BT = sc.nextInt();

//create processNode
			Node newNode = new Node(processName, AT, BT);

//add process to pq
			pq.add(newNode);

//create another process?
			System.out.println("Would you like to create another process?<1/0>: ");
			int create = sc.nextInt();

			repeat = create == 1 ? true : false;

		}

	}
	
	public static void displayTable() {
		
		processing();
		
		System.out.println(" Pid AT BT CT TAT WT");
		
		while(!pq.isEmpty()) {
			
			Node p= pq.remove();
			System.out.println(p.processName+" "+p.AT+" "+p.BT+" "+p.CT+" "+p.TAT+" "+ p.WT);
		}
	}
}

public class CPUscheduling extends FCFS456 {

	public static void main(String[] args) {

		boolean repeat = true;
		while (repeat) {

			System.out.println("Enter the operation no.you would like to perform:" + "\n1.Create process"
					+ "\n2.View Table");
			int choice = sc.nextInt();

			switch (choice) {

			case 1:
				createProcess();
				break;
			
			case 2: 
				displayTable();
				break;
				
			default:
				System.out.println("Enter valid choice");
				break;

			}
		}
	}
}
