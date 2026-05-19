package triangle_pattern;

//import java.util.Scanner;

public class triangle_pattern9_next4 {

	public static void main(String[] args) {
		int i;// row
		int j; // Column
		int k; // space
		int n = 5;

		for (i = 1; i <= n; i++) {
			for (k = 2; k <= i; k++) { // space from second line
				System.out.print(" ");
			}
			for (j = 1; j <= n; j++) { // print * from frist line first row
				System.out.print("*");
			}

			System.out.println();
		}
	}
}