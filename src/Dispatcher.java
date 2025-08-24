package learning;

import java.util.*;

public class Dispatcher {
	public static void main(String[] args) {
		LinesAndPointsIntersectionFinder intersections = new LinesAndPointsIntersectionFinder();
		Scanner scanner = new Scanner(System.in);
		int intInput;
		programm:
		while(true) {
			System.out.println("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n" + intersections + "\n");
		    intInput = Controller.readIntInput(scanner, "Add point - 1\nRemove point - 2\nSave - 3\nLoad - 4\nExit - 5\n- ");
		    switch(intInput){
		        case 1:
		            intersections.addPoint(new Point(Controller.readIntInput(scanner, "x - "), Controller.readIntInput(scanner, "y - ")));
		        	break;
		        case 2:
		         	intersections.removePoint(new Point(Controller.readIntInput(scanner, "x - "), Controller.readIntInput(scanner, "y - ")));
		        	break;
		        case 3:
		        	try {
		        		intersections.serializeTo(Controller.readStringInput(scanner, "Enter path - "));
		        		Thread.sleep(1000);
		        	}catch(Exception e) {
		        		e.printStackTrace();
		        	}
		        	break;
		        case 4:
		        	try {
		        		intersections = LinesAndPointsIntersectionFinder.deserializeFrom(Controller.readStringInput(scanner, "Enter path - "));
		        		Thread.sleep(1000);
		        	}catch(Exception e) {
		        		e.printStackTrace();
		        	}
		        	break;
		        case 5:
		        	break programm;
		        default:
		        	System.out.println("Invalid input! Try again.");
		    }
		}
	}
}
//    OutputFiles/LINES