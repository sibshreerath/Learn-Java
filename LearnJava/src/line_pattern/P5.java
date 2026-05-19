package line_pattern;

public class P5 {

	public static void main(String[] args) {
		int i;// row
		int j;
		int n = 5;

		int px = n; // left side print control
		int py = n;// right side print control

		// declare row length as i
		for (i = 1; i <= n; i++) {
			for (j = 1; j <= n * 2; j++) {  // 9 coloumns
				
				if (j == px || j == py) { //increment in right side and decrement in left side
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			px--;
			py++;

			System.out.println();
		}
	}
}