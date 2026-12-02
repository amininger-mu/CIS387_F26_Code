public class Parentheses {

	static void balancedParentheses(String s, int N, int open) {
		if (N == 0 && open == 0) {
			System.out.println(s);
			return;
		}

		if (open > 0) {
			balancedParentheses(s + ")", N, open-1);
		}
		if (N > 0) {
			balancedParentheses(s + "(", N-1, open+1);
		}
	}

	public static void main(String[] args) {
		int N = Integer.parseInt(args[0]);
		balancedParentheses("", N, 0);
	}
}
