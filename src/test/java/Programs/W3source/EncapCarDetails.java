package Programs.W3source;

public class EncapCarDetails {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EncapsulationCar car=new EncapsulationCar();
		car.setCompName("Ford");
		car.setModel("Mustang Shelby Cobra");
		car.setYear(2025);
		car.setMileage(10);
		String company_name = car.getCompName();
        String model_name = car.getModel();
        int year = car.getYear();
        double mileage = car.getMileage();
        System.out.println("Company Name: " + company_name);
        System.out.println("Model Name: " + model_name);
        System.out.println("Year: " + year);
        System.out.println("Mileage: " + mileage);
	}

}
