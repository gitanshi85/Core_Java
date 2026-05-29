package day4revision;

public class demo8pattrenhomework3 {

	public static void main(String[] args) {
		// x for row,y for columns, and row denotes the number of rows to print
		int x, y, row = 5;
		// outer loop for rows
		for (x = 0; x < row; x++) {
			// inner loop for space
			for (y = row-x; y>1;y--) {
				// To prints between two stars
				System.out.print(" ");

			}
			// inner loop for columns
			for (y = 0; y <= x; y++) {
				// To print stars
				System.out.print("* ");

			}
			// cursor goes to the new line after printing each line.
			System.out.println();
		}

	}

}
