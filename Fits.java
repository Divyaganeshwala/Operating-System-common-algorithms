package Osl456;
import java.util.*;

public class Fits {
 
			static void firstFit(int blockSize[], int m, int processSize[], int n) { 
				
				// Stores block id of the 
				// block allocated to a process 
				int allocation[] = new int[n]; 
			
				// Initially no block is assigned to any process 
				for (int i = 0; i < allocation.length; i++) 
					allocation[i] = -1; 
			
				// pick each process and find suitable blocks 
				// according to its size ad assign to it 
				for (int i = 0; i < n; i++) { 
					
					for (int j = 0; j < m; j++) { 
						
						if (blockSize[j] >= processSize[i]) {
							
							// allocate block j to p[i] process 
							allocation[i] = j; 
			
							// Reduce available memory in this block. 
							blockSize[j] -= processSize[i]; 
			
							break; 
						} 
					} 
				} 
			
				System.out.println("\nProcess No.\tProcess Size\tBlock no."); 
				for (int i = 0; i < n; i++) { 
					
					System.out.print(" " + (i+1) + "\t\t" + 
									processSize[i] + "\t\t"); 
					if (allocation[i] != -1) 
						System.out.print(allocation[i] + 1); 
					else
						System.out.print("Not Allocated"); 
					System.out.println(); 
				} 
			} 
	 

			static void bestFit(int blockSize[], int m, int processSize[], int n) { 
			// Stores block id of the block allocated to a 
			// process 
			int allocation[] = new int[n]; 
		
			// Initially no block is assigned to any process 
			for (int i = 0; i < allocation.length; i++) 
				allocation[i] = -1; 
		
			// pick each process and find suitable blocks 
			// according to its size ad assign to it 
			for (int i=0; i<n; i++) { 
				// Find the best fit block for current process 
				int bestIdx = -1; 
				for (int j=0; j<m; j++) {
					
					if (blockSize[j] >= processSize[i]) { 
						if (bestIdx == -1) 
							bestIdx = j; 
				
						else if (blockSize[bestIdx] > blockSize[j]) 
							bestIdx = j; 
					} 
				} 
		
				// If we could find a block for current process 
				if (bestIdx != -1) { 
					// allocate block j to p[i] process 
					allocation[i] = bestIdx; 
		
					// Reduce available memory in this block. 
					blockSize[bestIdx] -= processSize[i]; 
				} 
			} 
		
			System.out.println("\nProcess No.\tProcess Size\tBlock no."); 
			for (int i = 0; i < n; i++) { 
				System.out.print(" " + (i+1) + "\t\t" + processSize[i] + "\t\t"); 
				if (allocation[i] != -1) 
					System.out.print(allocation[i] + 1); 
				else
					System.out.print("Not Allocated"); 
				System.out.println(); 
			} 
		} 

		static void worstFit(int blockSize[], int m, int processSize[], int n) { 
			// Stores block id of the block allocated to a 
			// process 
			int allocation[] = new int[n]; 
		
			// Initially no block is assigned to any process 
			for (int i = 0; i < allocation.length; i++) 
				allocation[i] = -1; 
		
			// pick each process and find suitable blocks 
			// according to its size ad assign to it 
			for (int i=0; i<n; i++) {
				
				// Find the best fit block for current process 
				int wstIdx = -1; 
				for (int j=0; j<m; j++) { 
					if (blockSize[j] >= processSize[i]) { 
						if (wstIdx == -1) 
							wstIdx = j; 
						else if (blockSize[wstIdx] < blockSize[j]) 
							wstIdx = j; 
					} 
				} 
		
				// If we could find a block for current process 
				if (wstIdx != -1) {
					
					// allocate block j to p[i] process 
					allocation[i] = wstIdx; 
		
					// Reduce available memory in this block. 
					blockSize[wstIdx] -= processSize[i]; 
				} 
			} 
		
			System.out.println("\nProcess No.\tProcess Size\tBlock no."); 
			for (int i = 0; i < n; i++) {
				
				System.out.print(" " + (i+1) + "\t\t" + processSize[i] + "\t\t"); 
				if (allocation[i] != -1) 
					System.out.print(allocation[i] + 1); 
				else
					System.out.print("Not Allocated"); 
				System.out.println(); 
			} 
		} 
		
		static Scanner sc= new Scanner(System.in);
		// Driver Method 
		public static void main(String[] args) {
			
			System.out.println("How many processes?: ");
			int n= sc.nextInt();
			int processSize[] = new int[n];
			
			int blockSize[] = new int[n];
			
			for(int i= 0; i< n; i++) {
				
				System.out.println("Enter process size: ");
				processSize[i]= sc.nextInt(); 
			} 
			
			for(int i= 0; i< n; i++) {
				
				System.out.println("Enter block size: ");
				blockSize[i]= sc.nextInt(); 
			} 
			 
			int ps[] = new int[n];
			int bs[] = new int[n];
			
			int repeat= 1;
			while(repeat== 1) {
				
				System.out.println("Enter choice no.: "
						+ "\n1.firstFit"
						+ "\n2.bestfit"
						+ "\n3.worstfit"
						+ "\n4.Exit");
				int choice= sc.nextInt();
				
				switch(choice){
					
				case 1:
					
					for(int i= 0; i< n; i++) {
						ps[i]= processSize[i]; 
					} 
					
					for(int i= 0; i< n; i++) {
						bs[i]= blockSize[i]; 
					} 
					 
					firstFit(bs, n, ps, n);
					break;
					
				case 2:
					
					for(int i= 0; i< n; i++) {
						ps[i]= processSize[i]; 
					} 
					
					for(int i= 0; i< n; i++) {
						bs[i]= blockSize[i]; 
					} 
					bestFit(bs, n, ps, n);
					break;
					
				case 3:
					
					for(int i= 0; i< n; i++) {
						ps[i]= processSize[i]; 
					} 
					
					for(int i= 0; i< n; i++) {
						bs[i]= blockSize[i]; 
					} 
					worstFit(bs, n, ps, n); 
					break;
					
				case 4:
					
					repeat= 0;
					break;
				
				default:
					
					System.out.println("Enter a valid choice.");
					break;
				}
				
			}
			
		}  

}
