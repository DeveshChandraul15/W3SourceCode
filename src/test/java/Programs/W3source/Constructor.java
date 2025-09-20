package Programs.W3source;

import org.testng.annotations.Test;

public class Constructor {
	private String name;
	private int age;
	private String color;

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;

	}

	public Constructor(String name, int age) {
		this.name = name;
		this.age = age;
	}
	public Constructor(String name, int age ,String color) {
		this.name = name;
		this.age = age;
		this.color=color;
	}

	public static void main(String[] args) {
		Constructor c = new Constructor("Devesh", 34);
		Constructor ch=new Constructor("Ram", 32, "Brown");
		System.out.println(c.name);
		System.out.println(c.age);
		System.out.println(ch.getName());
		System.out.println(ch.getAge());
		System.out.println(ch.getColor());
	}
}
