package Pattern;

public class P7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int i;
		int j;
		int n = 10;

		for (i = 1; i <= n; i++) {
			for (j = 1; j <= n; j++) {
				if (i == 1 || i == n || j == 1 || j == n) {
					System.out.print("*");
				} else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}

	}
}
