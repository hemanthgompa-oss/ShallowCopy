package Com.Oops;

public class Student {
	int id=101;
	String name= "Hemanth";
	String address="hyderabad";

	public static void main(String[] args) {
		Student s1= new Student();
		Student s2= new Student ();
		s2.id= s1.id;
		s2.name= s1.name;
		s2.address=s1.address;
		
		s2.name= "kumari";
		System.out.println("Student s2:" +s2.name);

	}

}
