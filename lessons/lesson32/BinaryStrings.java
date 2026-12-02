public class BinaryStrings {

	static void printBinaryStrings(String prefix, int L) {
		if (L == 0) {
			System.out.println(prefix);
			return;
		}

		printBinaryStrings(prefix + "0", L-1);
		printBinaryStrings(prefix + "1", L-1);
	}

	public static void main(String[] args) {
		int L = Integer.parseInt(args[0]);
		printBinaryStrings("", L);
	}
}
