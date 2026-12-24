	package CountTheNumberOfObjectsUsingStatic;

public class Count {

	static int count = 0;
	
	public Count() {
		count++;
		System.out.println(count);
	}
	public static void main(String[] args) {
		Count c = new Count();
		Count c1 = new Count();
		Count c2 = new Count();
		
		System.out.println("Count objects:"+count);
		
	}
}
