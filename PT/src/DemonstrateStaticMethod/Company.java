package DemonstrateStaticMethod;

public class Company {

    static String companyName = "Infosys";

    public static void display() {
    	
        System.out.println(companyName);
    }

    public static void main(String[] args) {

        Company.display();
    }
}
