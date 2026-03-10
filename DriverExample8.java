import java.util.*;
class Address 
{
	String area ;
	String city ;
	int pincode ;

	Address(String area, String city, int pincode)
	{
		this.area = area ;
		this.city = city ;
		this.pincode = pincode ;
	}
	void displayAddress()
	{
		System.out.println("Area :"+area+",City :"+city+" Pincode :"+pincode);
	}
}
class Education{
	String course ;
	int yop ;
	double per ;

	Education(String course, int yop, double per)
	{
		this.course = course ;
		this.yop = yop ;
		this.per = per ;
	}
	void displayEducation()
	{
		System.out.println("Course : "+course+",YOP : "+yop+",Percentage :"+per);
	}
}
class Student
{
	static int id = 2342 ;
	String sid ;
	String sname ;
	long contact ;
	ArrayList<Education> edu = new ArrayList<Education>();
	Address address ;
	{
		this.sid = "STD"+id++;
	}
	Student(String name, long contact, 
     ArrayList<Education> edu , Address address)
	{
		this.sname = name ;
		this.contact = contact ;
		this.edu = edu ;
		this.address = address ;
	}
	void displayStudent()
	{
		System.out.println();
		System.out.println("SID :"+sid);
		System.out.println("Name :"+sname);
		System.out.println("Contact :"+contact);
		address.displayAddress();
		for(Education ele : edu){
			ele.displayEducation();
		}
	}
}
class StudentManagement
{
	ArrayList<Student> list = new ArrayList<Student>();

	void feature()
	{
		for (; ; ) {
			System.out.println("\n****** WELCOME ****** \n");
			System.out.println("1.Add Student");
			System.out.println("2.View Student");
			System.out.println("3.Remove Student");
			System.out.println("4.Update Student");
			System.out.println("5.Logout\n");
			System.out.print("Enter your option :");
			int opt = new Scanner(System.in).nextInt();
			switch(opt)
			{
			case 1 -> addStudent();
			case 2 -> viewStudent();
			}
		}
	}
	public void viewStudent(){
		System.out.println("\n****** VIEW STUDENT ****** \n");
		System.out.println("1.View All");
		System.out.println("2.Search student");
		System.out.println("3.Back");
		System.out.print("Enter option :");
		int opt = new Scanner(System.in).nextInt();

		switch(opt)
		{
		case 1 ->viewAllStudent();
		case 2 ->searchStudent();
		case 3 ->{break;}
		default->System.out.println("\nInvalid Input\n");
		}
	}
	public void searchStudent(){
		System.out.println("\n****** Search Student ******");
		if(list.size()==0){
			System.out.println("\n NO STUDENT DATA FOUND \n");
		}
		System.out.println("Enter sid : ");
		String sid = "SID"+new Scanner(System.in).nextInt();

		for(Student ele : list){
			if(sid.equals(ele.sid)){
				ele.displayStudent();
				return ;
			}
		}
		System.out.println("\n STUDENT NOT FOUND\n");
	}
	public void viewAllStudent(){
		System.out.println("\n ****** VIEW ALL STUDENT *******");
		if(list.size()==0){
			System.out.println("\n NO OF STUDENT DATA FOUND \n");
		}
		for(Student ele : list){
			ele.displayStudent();
		}
	}
	public void addStudent()
	{
		System.out.println("\n ****** ADD STUDENT ******\n");

		System.out.println("Name : ");
		String name = new Scanner(System.in).nextLine();
		System.out.print("Contact : ");
		long contact = new Scanner(System.in).nextLong();

		System.out.print("Area : ");
		String area = new Scanner(System.in).nextLine();
		System.out.print("city : ");
		String city = new Scanner(System.in).next();
		System.out.print("Pincode :");
		int pincode = new Scanner(System.in).nextInt();

		Address address = new Address(area,city,pincode);

		ArrayList<Education> edu = new ArrayList<Education>();

		for (; ; ) {
			System.out.println("\nCourse :");
			String course = new Scanner(System.in).next();
			System.out.print("Yop :");
			int yop = new Scanner(System.in).nextInt();
			System.out.print("per :");
			double per = new Scanner(System.in).nextDouble();

			Education obj = new Education(course,yop,per);
			edu.add(obj);

			System.out.println("Do u want to add more edu info");
			String resp = new Scanner(System.in).next().toUpperCase();
			if(resp.equals("yes")){
				continue;
			}else{
				break ;
			}
		}
		Student student = new Student(name,contact,edu,address);
		list.add(student);
	}
}
class DriverExample8{
	public static void main(String[] args) {
		new StudentManagement().feature();
	}
}