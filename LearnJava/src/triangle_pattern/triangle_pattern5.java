package triangle_pattern;

public class triangle_pattern5 {

	public static void main(String[] args) {
		int i;// row
		int j; // coloumn
		int k; // space
		int n = 5;
		for (i = 1; i <= n; i++) {
			for (k = 1; k <= n - i; k++) {
				System.out.print(" ");
			}
			for (j = 1; j <= i; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}
}