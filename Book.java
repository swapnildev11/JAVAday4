package Sep26;

public class Book {
	
	String title;
	double price;
	Book(String title,double price){
		this.title=title;
		this.price=price;
	}
	Book(Book b){
		this.title=b.title;
		this.price=b.price;
	}
	public void display(){
		System.out.println("Title : "+title);
		System.out.println("Price : "+price);
	}
	public static void main(String[] args) {
		Book b1=new Book("JAVA",400);
		b1.display();
		Book b2=new Book(b1);
		b2.display();
	}

}
