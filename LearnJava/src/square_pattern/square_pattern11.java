package square_pattern;

//import java.util.Scanner;

public class square_pattern11 {

	public static void main(String[] args) {
		int i;// row
		int j;
		int n = 15;

		// declare row length as i
		for (i = 1; i <= n; i++) {
			for (j = 1; j <= n; j++) {
				if (i == (n / 2) + 1 || j == (n / 2) + 1 || i == j || i + j == n + 1) {
					System.out.print("x ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
	}
}