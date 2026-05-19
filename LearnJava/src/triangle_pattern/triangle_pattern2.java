package triangle_pattern;

public class triangle_pattern2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int i;
		int j;
		int n = 5;
		for (i = 1; i <= n; i++) {
			for (j = 5; j >= i; j--) {
				System.out.print("* ");
			}
			System.out.println();
		}

	}

}
