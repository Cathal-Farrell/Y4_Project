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
			System.out.println();
			complete = test1.play(0);
			if (testCount == 1 || i%10 == 9) System.out.println(complete ? "Level Complete" : "Level Failed");
			if (complete) {
				successCount++;
			}
			test1.reset();	
		}
		
		System.out.println("\n\n"+ successCount + " successfull tests");

	}

}
