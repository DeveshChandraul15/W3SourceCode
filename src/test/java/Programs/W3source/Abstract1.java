package Programs.W3source;

public class Abstract1 extends Abstract {
	private double radius;

   
    public void Circle(double radius) {
        this.radius = radius;
    }
    @Override
	public double area() {
		// TODO Auto-generated method stub
		 return Math.PI * radius * radius;
	}
    @Override
	public double perimeter() {
		// TODO Auto-generated method stub
		return 2 * Math.PI * radius;
	}
}
