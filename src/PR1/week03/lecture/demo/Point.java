package PR1.week03.lecture.demo;

public class Point {
	// fields, attributes *
	private String name; // optional, mutable
	private double positionX;  // required, mutable
	private double positionY; // required, mutable
	private String color = "#000"; // optional, default value = "#000", mutable

	// constructors *
	public Point(){
		this.positionX = 0.0; // default value
		this.positionY = 0.0;
	}

	public Point(double newPositionX, double newPositionY) {
		this.positionX = newPositionX;
		this.positionY = newPositionY;
	}

	public Point(double newPositionX, double newPositionY, String newName) {
		this.positionX = newPositionX;
		this.positionY = newPositionY;
		this.name = newName;
		this.color = "#fff"; // default value
	}

	public Point(double newPositionX, double newPositionY, String newName, String color) {
		this.positionX = newPositionX;
		this.positionY = newPositionY;
		this.name = newName;
		this.color = color;
	}

	// getters * || All fields should have this
	public String getName(){
		return this.name;
	}
	public double getPositionX(){
		return this.positionX;
	}

	public double getPositionY(){
		return this.positionY;
	}
	public String getColor(){
		return this.color;
	}

	// setters * | Only mutable fields
	public void setName(String name) {
		this.name = name;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public void setPositionX(double positionX) {
		this.positionX = positionX;
	}

	public void setPositionY(double positionY) {
		this.positionY = positionY;
	}

	// validators
	// other methods *
	public void goRight(){
		this.positionX+=1;
	}
	public void goLeft(){
		this.positionX -= 1;
	}

	// toString *
	public String toString(){
		return "Point[name="+this.getName()+", x="+this.getPositionX()+", y="+this.getPositionY()+", color="+this.getColor()+"]";
	}

	// comparator
}
