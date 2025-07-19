
public class Human {
	private int legs;
	String name;
	int weight;
	int height;
	
	Human(){
		legs=2;
		name="myname";
		weight=50;
		height=160;
	}
	
	Human(int lgs, String nam, int wgt, int ht){
		if(lgs>2) {
			legs=2;
		}
		
		name = nam;
		weight=wgt;
		height=ht;
	}
	
	void printLegs() {
		System.out.println(this.legs);
	}

}
