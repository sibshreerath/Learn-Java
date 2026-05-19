package line_pattern;

public class P6 {

	public static void main(String[] args) {
		int i;// row
		int j;
		int n = 5;

		int px = 1; // left side print control
		int py = n * 2 - 1;// right side print control (two times n-1)

		// declare row length as i
		for (i = 1; i <= n; i++) {
			for (j = 1; j <= n * 2; j++) { // 9 coloumns

				if (j == px || j == py) { // increment in right side and decrement in left side
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			px++;
			py--;

			System.out.println();
		}
	}
}