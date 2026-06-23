package PR1.week01.lecture.demo;

public class OperatorDemo {
	public static void main(String[] args) {
		double x = 1.0;
		double y = 5.0;
		double z = x-- + (++y);
		// z = x; = 1
		// x = x - 1; = 0
		// y = y + 1; = 6
		// z = z + y; = 1 + 6 = 7
	}
}
