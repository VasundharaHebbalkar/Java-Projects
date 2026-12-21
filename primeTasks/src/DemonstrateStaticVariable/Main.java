package DemonstrateStaticVariable;

public class Main {
	
	public static void main(String[] args) {
		
		Student s = new Student();
		
		s.rollNo = 20;
		s.name = "Sakshi";
		
		System.out.println(s.rollNo+"  "+s.name+"  "+s.clgName);
		
		Student s1 = new Student();
		
		s1.rollNo = 34;
		s1.name = "Saee";
		
		System.out.println(s.rollNo+"  "+s.name+"  "+s.clgName);
		
		Student s2 = new Student();
		
		s2.rollNo = 41;
		s2.name = "Abhi";
		
		System.out.println(s.rollNo+"  "+s.name+"  "+s.clgName);
	}

}
