package test;

import java.util.Scanner;

public class Testing {

	public static void main(String[] args) {
		
		TestMCTS test1 = new TestMCTS();
		test1.setPrintMove(true);

		
		Scanner sc = new Scanner(System.in);
		
		
		System.out.println("How many tests?");
		int testCount = Integer.parseInt(sc.next());
		
		boolean complete;
		int successCount = 0;
		

		
		for (int i = 0; i < testCount; i++) {
			complete = test1.play(0);
			if (testCount == 1) System.out.println("Attempt Completed");
			if (i%100 == 99) System.out.println("100 Attempts Completed");
			if (complete) {
				successCount++;
			}
			test1.reset();	
		}
		
		System.out.println("\n\n"+ successCount + " successfull tests");

	}

}
