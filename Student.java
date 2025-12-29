package employeeApp;

public class Student {

	public static void main(String[] args) {
		String s1 = new String("Umesh").intern();
		String s2 = new String("Umesh").intern();
		System.out.print(s1 == s2);
	}

}
