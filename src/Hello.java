import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Hello {

	public static void main(String[] args) throws Exception {
		System.out.println("Start Selenium WebDriver");
		WebDriver d = new ChromeDriver();
//		d.get("https://www.selenium.dev/downloads/");
//		Thread.sleep(3000);
//		d.quit();
		System.out.println("Stop Selenium WebDriver");
		//primitive data types
		//byte, short,int long 
		//float, double
		//char
		//boolen
		//int x; //declaration
		//x=10;//Initialization
		int x ;
		x = 10;
		
		if(x>10) {
			x=x+1;
			x=x+2;
		}else if(x<10) {
			System.out.println("here x value is equal to 10");
		}
		else {
			System.out.println("this is in else block");
		}
		
		System.out.println("x has the value = "+(x+1));
		char a = 'o';
		System.out.println("a has the value = "+a);
		boolean t = true;
		System.out.println("t has the value = "+t);
		float f = 123.11f;
		System.out.println("f has the value = "+f);
		
		String n = "prasad kumar 1 + #$%";
		System.out.println("n has the value = "+n);
		//if, if-else, if else else if,
		//for, while switch do-while
		
		
		Functions.sum(20, 1);
	}

}
