
public class SoftwareCompany {

	public static void main(String[] args) {
		Laptop t1 = new Laptop();
		t1.brand="Dell";
		t1.color="black";
		t1.ram=32;
		t1.storage=100;
		
//		t1.playGames();
		
		Human Emp1 = new Human(3,"Sandeep",60, 171);
//		Emp1.legs=100;
		Emp1.printLegs();
		
		
		Car xuv = new Car();
		xuv.wheels=4;
		xuv.gears=4;
//		xuv.seats=2;
		xuv.drive();
		
		Vehicle lorry =  new Vehicle();
		lorry.wheels=10;
		lorry.brand = "Tata";
		lorry.drive();
		
		
		
		

	}

}
