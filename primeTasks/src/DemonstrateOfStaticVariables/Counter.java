package DemonstrateOfStaticVariables;

public class Counter {
	
static int count = 0;
	
	public Counter() {
		count++;
		System.out.println(count);
	}
	public static void main(String[] args) {
		Counter counter = new Counter();
		Counter counter1 = new Counter();
		Counter counter3 = new Counter();
		
		
	}

}
