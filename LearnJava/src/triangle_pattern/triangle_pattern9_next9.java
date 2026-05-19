package triangle_pattern;

//import java.util.Scanner;

public class triangle_pattern9_next9 {

	public static void main(String[] args) {
		int i;// row
		int j; // Column
		int k; // space
		int n = 5;

		// declare row length as i
		for (i = 1; i <= n; i++) {

			// declare space starting from second row first column and increment +1 with
			// next row
			for (k = n-1; k >= i; k--) {
				System.out.print(" ");
			}

			// declare star starting from first row first column
			for (j = 1; j <= n; j++) {
				System.out.print("*");
			}
			
			for (k = 2; k <= i; k++) { // space from second line
				System.out.print(" ");
			}

			for (k =2; k <= i; k++) { // space from second line
				System.out.print(" ");
			}

			for (j = 1; j <= n; j++) { // print * from frist line first row
				System.out.print("*");
			}

			System.out.println();
		}
	}
}