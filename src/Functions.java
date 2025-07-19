
public class Functions {

	public static void main(String[] args) {
		int a=10, b=100;
		
		sum(a,b);//method call
		int result1 = test();
		System.out.println(result1);
		int result2 = test();	
		System.out.println(result2);
	}
	
	//method
	//arguments -  x, y
	
	static void sum(int x, int y) { //method declaration
		System.out.println("addition of "+x +" with "+y +" is = "+ (x+y)); // method definition or body
	}
	
	static int test() {
		int f = 111;
		System.out.println("test method is called now1");
		System.out.println("test method is called now2");
		System.out.println("test method is called now3");
		System.out.println("test method is called now4");
		return f;
	}

}
