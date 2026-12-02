package loopspack;

public class InfiniteLoop {
	public static void main(String[] args) {
        int i = 1;
		while (true) {
			if (i == 50000) {
				break;
			}
			System.out.println(i);
			i++;
		}

	}
}
