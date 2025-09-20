package Programs.W3source;

public class Inheritence1 extends Inheritence {

	public Inheritence1(int salary) {
		super(salary);
		
	}
	public void work() {
        
        System.out.println("\nManaging employees");
    }

    
    public void addEmployee() {
        // Print a message indicating a new employee is being added
        System.out.println("\nAdding new employee!");
    }

	public static void main(String[] args) {
		
		Inheritence1 in =new Inheritence1(salary);
		in.addEmployee();
	}

}
