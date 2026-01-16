
public class DemoMethod2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//fist=must create object of a class 
		DemoMethod2 data = new DemoMethod2();
		String name = data.getData();
		System.out.println(name);
		
		//Invoke DemoMethod3 from file
		DemoMethod3 dm3 = new DemoMethod3();
		String name3 = dm3.getUserData();
		System.out.println(name3);
		
		getData2();		//belongs to static getData()
		
	}
	//methods goes here
	//method tight to Object of a Class 'DemoMethod2 data = new DemoMethod2()'
	public String getData() {
		//code goes here
		System.out.println("Welcome to Udemy");
		return "Hello world";
	}
	//method is tight to Class level 'DemoMethod2'
	//line no longer needed: DemoMethod2 data = new DemoMethod2()-
	// data.getData()
	public static String getData2() {
		//code goes here
		System.out.println("Welcome to Udemy");
		return "Hello world";
	}
	
}
