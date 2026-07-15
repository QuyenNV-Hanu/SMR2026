package PR1.week03.lecture.demo;

public class Main {
	public static void main(String[] args) {
		Point myPoint = new Point();
		System.out.println(myPoint);
		Point pointB = new Point(3.5, 4.6);
		System.out.println(pointB);
		pointB.setColor("#f0f0f0"); // NOT pointB.color = "#fofofo"
		System.out.println(pointB);
		pointB.goRight();
		System.out.println(pointB);
	}
}
