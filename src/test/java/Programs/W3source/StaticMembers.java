package Programs.W3source;

public class StaticMembers {
	private static int count=0;
	public StaticMembers() {
		
		count++;
	}
	public static int getCount() {
        return count;
    }
	public static int mathUtility(int a,int b) {
		return a+b;
	}
	static int initialValue;
    static {
        initialValue = 1000;
        System.out.println("Static block: initialValue initialized to " + initialValue);
    }
    public static final double PI = 3.14159;

    // Method to calculate the area of a circle given its radius
    public static double calculateArea(double radius) {
        return PI * radius * radius;
    }
	public static void main(String[] args) {
		StaticMembers s=new StaticMembers();
		System.out.println(s.count);
		System.out.println(s.initialValue);
		double radius=5.0;
		System.out.println(s.calculateArea(radius));
		StaticMembers s1=new StaticMembers();
		System.out.println(StaticMembers.count);
		int sum=mathUtility(10, 9);
		System.out.println(sum);
	}

}
