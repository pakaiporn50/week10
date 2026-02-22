/*public class Fullname {
   String firstname;
   String lastname;

   public void display() {
	   System.out.print(firstname + " " + lastname);
   }
}


public class Customer {
    int id;
    Fullname name;
    String tel;

    public void display() {
    	System.out.print(id + " ");
    	name.display();
    	System.out.println(" " + tel);
    }
}
public class Employee {
    int id;
	Fullname name;
	double salary;

    public void display() {
    	System.out.print(id + " ");
    	name.display();
    	System.out.println(" " + salary);
    }
}

public class Test {
	public static void main(String[] args) {
		Employee e1 = new Employee();
		Customer c1 = new Customer();
		Fullname f1 = new Fullname();
		Fullname f2 = new Fullname();

		f1.firstname = "Jane";
		f1.lastname = "Smith";

		f2.firstname = "Robert";
		f2.lastname = "Peterson";

		e1.id = 111;
		e1.name = f2;
		e1.salary = 20000;

		c1.id = 101;
		c1.name = f1;
		c1.tel = "0879208767";

		c1.display();
		e1.display();
	}
}



*/