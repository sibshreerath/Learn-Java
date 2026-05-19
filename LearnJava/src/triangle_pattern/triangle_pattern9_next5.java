package triangle_pattern;

//import java.util.Scanner;

public class triangle_pattern9_next5 {

	public static void main(String[] args) {
		int i;// row
		int j; // Column
		int k; // space
		int n = 5;

		// declare row length as i
		for (i = 1; i <= n; i++) {

			// declare space starting from nth row till second column
			for (k = n - 1; k >= i; k--) {
				System.out.print(" ");
			}

			// declare star starting from nth row nth column
			for (j = 1; j <= n; j++) {
				System.out.print("*");
			}
			System.out.println();
		}
			// declare row length as i
			for (i = 1; i <= n; i++) {
				// declare space starting from second row first column and increment +1 with
				// next row
				for (k = 2; k <= i; k++) {
					System.out.print(" ");
				}
				// declare star starting from first row first column
				for (j = 1; j <= n; j++) {
					System.out.print("*");
				}
				System.out.println();
			}
	}
}