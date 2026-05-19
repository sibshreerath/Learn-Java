package triangle_pattern;

//import java.util.Scanner;

public class triangle_pattern9 {

	public static void main(String[] args) {
		int i;// row
		int j; // Column
		int k; // space
		int n = 5;

		/*
		 * System.out.print("Enter a number: "); Scanner s = new Scanner(System.in); int
		 * n = s.nextInt();
		 */
		// System.out.println(n);

		for (i = 1; i <= n; i++) { // ROW

			for (j = 1; j <= i; j++) {
				System.out.print("*");
			}
			for (k = n-1; k >= i; k--) { // to make only 4 spaces in row 1
				System.out.print(" ");
			}
			System.out.println();
		} //above traingle until 5th row
		
		for (i = 1; i <= n; i++) {
			for (j = n-1; j >= i; j--) {
				System.out.print("*");
			}
			for (k = 1; k <= i; k++) { /// if we set k=1 then it will print a blank space in starting
				System.out.print(" ");
			}			
			System.out.println();
		}
	}
}