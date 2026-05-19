package triangle_pattern;

public class triangle_pattern7 {

	public static void main(String[] args) {
		int i;// row
		int j; // coloumn
		int k; // space
		int n = 5;
		for (i = 1; i <= n; i++) {
			for (k = 2; k <= i; k++) { //started spacing from second line if we set k=1 it will give extra space in start
				System.out.print(" ");
			}
			for (j = n; j >= i; j--) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}
}