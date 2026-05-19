package line_pattern;

public class P3 {

	public static void main(String[] args) {
		int i;// row
		int j;
		int n = 5;

		// declare row length as i
		for (i = 1; i <= n; i++) {
			for (j = 1; j <= n; j++) {
				if (i == (n / 2) + 1) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
	}
}