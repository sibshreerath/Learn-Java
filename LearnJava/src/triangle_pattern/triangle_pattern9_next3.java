package triangle_pattern;

//import java.util.Scanner;

public class triangle_pattern9_next3 {

	public static void main(String[] args) {
		int i;// row
		int j; // Column
		int k; // space
		int n = 5;

		for (i = 1; i <= n; i++) {

			// space traingle in starting till second last row
			for (k = n; k >= i + 1; k--) {
				System.out.print(" ");
			}

			// it will print 5 stars in last coloumn
			for (j = 1; j <= n; j++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
}