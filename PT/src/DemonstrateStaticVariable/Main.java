package DemonstrateStaticVariable;

public class Main {

	public static void main(String[] args) {
		
		Student s = new Student();
		
		s.rollNo = 20;
		s.name = "Sakshi";
		
		System.out.println(s.rollNo+"  "+s.name+"  "+s.clgNmae);
		
		Student s1 = new Student();
		
		s1.rollNo = 18;
		s1.name = "Saee";
		
		System.out.println(s1.rollNo+"  "+s1.name+"  "+s1.clgNmae);
		
		Student s2 = new Student();
		
		s2.rollNo = 9;
		s.name = "Abhi";
		
		System.out.println(s2.rollNo+"  "+s2.name+"  "+s2.clgNmae);
	}
}
