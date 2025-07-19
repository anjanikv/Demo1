
public class Car extends Vehicle {
   public int gears;
   public String brand;
   Integer in =  new Integer(123);
   public void test() {
	   this.brand="jljk";
   }
   public void drive() {
	   super.drive();
	   System.out.println("running with "+wheels +" wheels this is from Car");
   }
}
