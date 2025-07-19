
public class Laptop {

	String color;
	String brand;
	int ram;
	int storage;

	Laptop() {
		color = "white";
		brand = "HP";
		ram = 10;
		storage = 50;
	}

	Laptop(String col, String brand, int ram, int storage) {
		color = col;
		this.brand = brand;
		this.ram = ram;
		this.storage = storage;
	}

	void palyMusic() {
		System.out.println("playing music...");
	}

//	void playVideo() {
//		if (storage > 100) {
//			System.out.println("playing video...");
//		} else {
//			System.out.println("can not play video!");
//		}
//	}

	void playVideo() {

		System.out.println("playing video song");

	}

	void playVideo(String movieName) {

		System.out.println("playing " + movieName);

	}

	private void playGames() {
		if (ram > 1000) {
			System.out.println("playing games...");
		} else {
			System.out.println("can not play games!");
		}
	}
	
	
	public static void sum(int a, int b) {
		System.out.println("sum is "+(a+b));
	}
	
	public static void sum(String a, String b) {
		System.out.println("sum is "+(a+b));
	}
	
	public static void sum(float a, float b) {
		System.out.println("sum is "+(a+b));
	}
	public static void sum(int a) {
		System.out.println("Incrementing to "+(++a));
	}

	public static void main(String[] args) {

		int name;
		Laptop kumarsLaptop = new Laptop();

		kumarsLaptop.brand = "dell";
		kumarsLaptop.color = "black";
		kumarsLaptop.ram = 1200;
		kumarsLaptop.storage = 110;

		kumarsLaptop.palyMusic();
		kumarsLaptop.playVideo();
		kumarsLaptop.playGames();

		Laptop bb = new Laptop();
		System.out.println(bb.color);
		System.out.println(bb.ram);
//      System.out.println(name);

		Laptop ted = new Laptop("blue", "sony", 110, 1000);
		System.out.println(ted.color);
		System.out.println(ted.brand);
		System.out.println(ted.ram);
		System.out.println(ted.storage);
		ted.palyMusic();
		ted.playGames();
		ted.playVideo("Top Gun");
		ted.sum("prasad", "kumar");
		ted.sum(11, 22);
		ted.sum(19.2f, 18.1f);
		ted.sum(100);
		
		int a=10, b=99;
		boolean c = false;
		int t=2;
		//?:
		int result = (a/t>0)?a:b;
		System.out.println(result);
		

	}

}
