package PR1.week01.tutorials;

public class PowTable {
	public static void main(String[] args) {
		// Declare variables
		// Scanner sc = new Scanner(System.in);
		// int a = 1, b = 2;
		int a = 1;
		int b = 2;

		// Prompt user to input sth


		// Process data

		// Print/Return the result

		System.out.println("a      b      pow(a , b)");
		System.out.printf("%-6d %-6d %6d\n", a, b, (int)Math.pow(a,b));
		a++;
		b++;
		System.out.printf("%-6d %-6d %6d\n", a, b, (int)Math.pow(a,b));
		a++;
		b++;
		System.out.printf("%-6d %-6d %6d\n", a, b, (int)Math.pow(a,b));
		a++;
		b++;
		System.out.printf("%-6d %-6d %6d\n", a, b, (int)Math.pow(a,b));
		a++;
		b++;
		System.out.printf("%-6d %-6d %6d", a, b, (int)Math.pow(a,b));
	}
}
