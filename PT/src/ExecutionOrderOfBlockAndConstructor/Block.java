package ExecutionOrderOfBlockAndConstructor;

public class Block {
	
	Block(){
		
		System.out.println("Constructor");
	}
	
	static {
		
		System.out.println("Static block");
	}
	
	{
		System.out.println("Non-static Block");
	}

	public void m2() {
		
		System.out.println("Normal method");
	}
	
	public static void main(String[] args) {
		System.out.println("Main method");
		Block b = new Block();
		b.m2();
	}
	
}
