package Programs.W3source;

public class Inheritence {
	public static int salary;

    // Constructor to initialize the salary of the employee
    public Inheritence(int salary) {
        this.salary = salary;
    }

    // Method to simulate the employee working
    public void work() {
        // Print a message indicating the employee is working
        System.out.println("working as an employee!");
    }

    // Getter method to retrieve the salary of the employee
    public int getSalary() {
        return salary;
    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
