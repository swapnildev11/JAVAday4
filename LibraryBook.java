package Sep26;

public class LibraryBook {
	int id;
	String title;
	String author;
	double price;
	
	LibraryBook(){
		this.id=0;
		this.title="Unknown";
		this.author="Unknown";
		this.price=price;
	}
	LibraryBook(int id,String title,String author,double price){
		this.id=id;
		this.title=title;
		this.author=author;
		this.price=price;
	}
	LibraryBook(LibraryBook b){
		this.id=b.id;
		this.title=b.title;
		this.author=b.author;
		this.price=b.price;	
	}
	public void display() {
		System.out.println("ID: "+id+", Title: "+title+", Author: "+author+", Price: "+price);
	}
	public static void main(String[] args) {
		 LibraryBook b1=new LibraryBook();
		 b1.display();
		 LibraryBook b2=new LibraryBook(101,"Clean Code","Robert Martin",550.5);
		 b2.display();
		 LibraryBook b3=new LibraryBook(b2);
		 b3.display();
	}
}
