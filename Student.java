package Sep26;

public class Student {
	String name;
	int age;
	
	Student(){
		System.out.println("Default Constructor");
	}
	Student(String name){
		this();
		this.name=name;
		System.out.println("Name : "+name);
	}
	Student(String name,int age){
		this(name);
		this.age=age;
		System.out.println("Age : "+age);
	}
	public static void main(String[] args) {
		
		Student s2=new Student("Swapnil");
		Student s3=new Student("Aniket",21);
	}
}
