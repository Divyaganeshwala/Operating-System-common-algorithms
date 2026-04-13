package Osl456;
import java.util.*;

public class Disk456{
	
	
	static void SCAN(int arr[], int head, String direction, int disk_size)
	{
	    int seek_count = 0;
	    int distance, cur_track;
	    Vector<Integer> left = new Vector<Integer>(),
	                    right = new Vector<Integer>();
	    Vector<Integer> seek_sequence = new Vector<Integer>();
	 
	    // appending end values
	    // which has to be visited
	    // before reversing the direction
	    if (direction == "left")
	        left.add(0);
	    else if (direction == "right")
	        right.add(disk_size - 1);
	 
	    for (int i = 0; i < arr.length; i++) 
	    {
	        if (arr[i] < head)
	            left.add(arr[i]);
	        if (arr[i] > head)
	            right.add(arr[i]);
	    }
	 
	    // sorting left and right vectors
	    Collections.sort(left);
	    Collections.sort(right);
	 
	    // run the while loop two times.
	    // one by one scanning right
	    // and left of the head
	    int run = 2;
	    while (run-- >0)
	    {
	        if (direction == "left") 
	        {
	            for (int i = left.size() - 1; i >= 0; i--) 
	            {
	                cur_track = left.get(i);
	 
	                // appending current track to seek sequence
	                seek_sequence.add(cur_track);
	 
	                // calculate absolute distance
	                distance = Math.abs(cur_track - head);
	 
	                // increase the total count
	                seek_count += distance;
	 
	                // accessed track is now the new head
	                head = cur_track;
	            }
	            direction = "right";
	        }
	        else if (direction == "right") 
	        {
	            for (int i = 0; i < right.size(); i++) 
	            {
	                cur_track = right.get(i);
	                 
	                // appending current track to seek sequence
	                seek_sequence.add(cur_track);
	 
	                // calculate absolute distance
	                distance = Math.abs(cur_track - head);
	 
	                // increase the total count
	                seek_count += distance;
	 
	                // accessed track is now new head
	                head = cur_track;
	            }
	            direction = "left";
	        }
	    }
	 
	    System.out.print("Total number of seek operations = "
	                        + seek_count + "\n");
	 
	    System.out.print("Seek Sequence is" + "\n");
	 
	    for (int i = 0; i < seek_sequence.size(); i++)
	    {
	        System.out.print(seek_sequence.get(i) + "\n");
	    }
	}
	static class Node {
	    
	    // represent difference between 
	    // head position and track number
	    int distance = 0; 
	     
	    // true if track has been accessed
	    boolean accessed = false; 
	}
	 
	
	static Scanner sc= new Scanner(System.in);
	
	public static void calculateDifference(int queue[], int head, Node diff[]){
		
		for (int i = 0; i < diff.length; i++) {
			
			diff[i].distance = Math.abs(queue[i] - head);
		}
	}
	
	public static int findMin(Node diff[]) {
	    int index = -1, minimum = Integer.MAX_VALUE;
	 
	    for (int i = 0; i < diff.length; i++) {
	        if (!diff[i].accessed && minimum > diff[i].distance) {
	                 
	            minimum = diff[i].distance;
	            index = i;
	         }
	    }
	    return index;
	}
	
	public static void SSTF(int request[], int head){
		if (request.length == 0)
		return;
		
		// create array of objects of class node    
		Node diff[] = new Node[request.length]; 
		
		// initialize array
		for (int i = 0; i < diff.length; i++) {
		
			diff[i] = new Node();
		}
		
		// count total number of seek operation    
		int seek_count = 0; 
		
		// stores sequence in which disk access is done
		int[] seek_sequence = new int[request.length + 1]; 
		
		for (int i = 0; i < request.length; i++) {
			
			seek_sequence[i] = head;
			calculateDifference(request, head, diff);
			
			int index = findMin(diff);
			
			diff[index].accessed = true;
			
			// increase the total count
			seek_count += diff[index].distance; 
			
			// accessed track is now new head
			head = request[index]; 
		}
		
		// for last accessed track
		seek_sequence[seek_sequence.length - 1] = head; 
		
		System.out.println("Total number of seek operations = "
		            + seek_count);
		             
		System.out.println("Seek Sequence is");
		
		// print the sequence
		for (int i = 0; i < seek_sequence.length; i++) {
			System.out.println(seek_sequence[i]);
		}
		
	}
	public static void FCFS(int arr[], int head, int workQueueSize) {
		int seekCount = 0;
	    int distance, curTrack;
	 
	    for (int i = 0; i < workQueueSize; i++) 
	    {
	        curTrack = arr[i];
	 
	        // calculate absolute distance
	        distance = Math.abs(curTrack - head);
	 
	        // increase the total count
	        seekCount += distance;
	 
	        // accessed track is now new head
	        head = curTrack;
	    }
	 
	    System.out.println("Total number of " + 
	                       "seek operations ie total number of cylinders used = " + 
	                        seekCount);
	 
	    // Seek sequence would be the same
	    // as request array sequence
	    System.out.println("Seek Sequence is");
	 
	    for (int i = 0; i < workQueueSize; i++)
	    {
	        System.out.println(arr[i]);
	    }
		
	}
	
	public static void CSCAN(int arr[], int head, int disk_size)
    {
        int seek_count = 0;
        int distance, cur_track;
 
        Vector<Integer> left = new Vector<Integer>();
        Vector<Integer> right = new Vector<Integer>();
        Vector<Integer> seek_sequence
            = new Vector<Integer>();
 
        // Appending end values which has
        // to be visited before reversing
        // the direction
        left.add(0);
        right.add(disk_size - 1);
 
        // Tracks on the left of the
        // head will be serviced when
        // once the head comes back
        // to the beginning (left end).
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < head)
                left.add(arr[i]);
            if (arr[i] > head)
                right.add(arr[i]);
        }
 
        // Sorting left and right vectors
        Collections.sort(left);
        Collections.sort(right);
 
        // First service the requests
        // on the right side of the
        // head.
        for (int i = 0; i < right.size(); i++) {
            cur_track = right.get(i);
 
            // Appending current track to seek sequence
            seek_sequence.add(cur_track);
 
            // Calculate absolute distance
            distance = Math.abs(cur_track - head);
 
            // Increase the total count
            seek_count += distance;
 
            // Accessed track is now new head
            head = cur_track;
        }
 
        // Once reached the right end
        // jump to the beginning.
        head = 0;
 
        // adding seek count for head returning from 199 to
        // 0
        seek_count += (disk_size - 1);
 
        // Now service the requests again
        // which are left.
        for (int i = 0; i < left.size(); i++) {
            cur_track = left.get(i);
 
            // Appending current track to
            // seek sequence
            seek_sequence.add(cur_track);
 
            // Calculate absolute distance
            distance = Math.abs(cur_track - head);
 
            // Increase the total count
            seek_count += distance;
 
            // Accessed track is now the new head
            head = cur_track;
        }
 
        System.out.println("Total number of seek "
                           + "operations = " + seek_count);
 
        System.out.println("Seek Sequence is");
 
        for (int i = 0; i < seek_sequence.size(); i++) {
            System.out.println(seek_sequence.get(i));
        }
    }
	public static void main(String[] args) {
		
//		System.out.println("Enter number of cylinders: ");
		int numCylinders= 200;
		
		System.out.println("Enter work queue size: ");
		int workQueueSize= sc.nextInt();
		
		int arr[]= new int[workQueueSize];
		
		System.out.println("Enter work queue elements: ");
		for(int i= 0; i< workQueueSize; i++) {
			
			System.out.println("Enter element: ");
			arr[i]= sc.nextInt();
		}
		
		System.out.println("Enter value of header position: ");
		int head= sc.nextInt();
		
		boolean repeat= true;
		
		while(repeat) {
			
			System.out.println("which operation would you like to perform?: "
					+ "\n1.FCFS"
					+ "\n2.SSTF"
					+ "\n3.SCAN"
					+ "\n4.CSCAN");
			
			int choice= sc.nextInt();
			switch(choice) {
				
			case 1:
				
				FCFS(arr, head, workQueueSize);
				break;
			case 2:
				
				SSTF(arr, head);
				break;
				
			case 3:
				
				System.out.println("Enter direction: ");
				String dir= sc.next();
				SCAN(arr, head, dir, workQueueSize);
				
			case 4:
				
				CSCAN(arr, head, numCylinders);
				break;
				
			default:
				System.out.println("Please enter a valid choice");
				break;
			}
			
		}
	}
} 
//{176, 79, 34, 60, 92, 11, 41, 114}
