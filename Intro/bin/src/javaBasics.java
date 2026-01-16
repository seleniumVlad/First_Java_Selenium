import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class javaBasics {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String[] arr = {"44sss", "hook", "batch"};
		int[] arr2 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
		
		System.out.println(Arrays.toString(arr));
		System.out.println(arr[1]);
		
		for(int i: arr2)
		{
			if (arr2[i] == 6) {
				System.out.println("contains");
				System.out.println(arr2[i]);
				break;
			}
				
		}
		System.out.println("------------");
		//---------
		ArrayList<Integer> names = new ArrayList<Integer>();
		names.add(4);
		names.add(5);
		names.add(6);
		System.out.println(names);
		
		for (int i: names) 
		{
			System.out.println(i);
		}
		System.out.println(names.contains(5));
		
		//contains() - only for ArrayList
		//contains() does NOT work for Arrays
		//replace contains() - use If statement for Arrays
		//----------------
		String a = "My name is Tim";
		System.out.println("Number of characters is: "+ a.length());
		//convert into array first
		
		for (int i=0; i<a.length(); i++) {
			System.out.println(a.charAt(i)); //extracts every character
		}
		//print in reverse
		System.out.println("Print in reverse");
		for (int i=a.length()-1; i>= 0; i--) {
			System.out.println(a.charAt(i));
		}
		
		//original code here
		
		
	}
	//Methods
	public String getData() 
	{
		System.out.println("Welcome to Java");
		return "This is new to me";
		
	}
	
		
}

