package square_pattern;

//import java.util.Scanner;

public class square_pattern8 {

	public static void main(String[] args) {
		int i;// row
		int j;
		int n = 5;

		// declare row length as i
		for (i = 1; i <= n; i++) {
			for (j = 1; j <= n; j++) {
				if (i == 1 || i == n || i == j || i + j == n + 1) {
					System.out.print("x ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
	}
}