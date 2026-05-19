package triangle_pattern;

//import java.util.Scanner;

public class triangle_pattern9_next {

	public static void main(String[] args) {
		int i;// row
		int j; // Column
		int k; // space
		int n = 5;

		for (i = 1; i <= n; i++) {
			for (j = n; j >= i; j--) {
				System.out.print(" ");
			}
			for (k = 2; k <= i; k++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}
}