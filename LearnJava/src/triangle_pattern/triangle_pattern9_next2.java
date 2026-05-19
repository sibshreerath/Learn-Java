package triangle_pattern;

//import java.util.Scanner;

public class triangle_pattern9_next2 {

	public static void main(String[] args) {
		int i;// row
		int j; // Column
		int k; // space
		int n = 5;

		for (i = 1; i <= n; i++) {
			for (k = 2; k <= i ; k++) {
				System.out.print(" "); // space less than the row number
			}
			for (j = n; j >= i; j--) {
				System.out.print("* "); // will print until row number with extra space
			}
			System.out.println();
		}
		for (i = 1; i <= n; i++) {
			for (k = n-1; k >= i; k--) { /// if we set k=1 then it will print a blank space in starting
				System.out.print(" ");
			}
			for (j =1; j <= i; j++) {
				System.out.print("* ");
			}
						
			System.out.println();
		}
	}
}