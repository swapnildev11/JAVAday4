package Sep26;
import java.util.Scanner;
public class PrimeNumberFromArray {

	public static void findPrimeNumber(int arr[]) {
	
		for(int i=0;i<arr.length;i++) {
			int count=0;
		   while(arr[i]!=0) {
			   int digits=arr[i]%10;
			   count++;
			   arr[i]/=10;
		   }
		   if(count==2) {
			   System.out.print(arr[i]+" ");
		   }
		}
	}
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the Array Size: ");
		int size=sc.nextInt();
		if(size<0) {
			System.err.println("Error...Array is Negative");
		}
		else if(size==0){
			System.err.println("Error...Array size of 0");
		}
		else {
			int arr[]=new int[size];
			System.out.println("Enter the Array Element: ");
			for(int i=0;i<arr.length;i++) {
		    arr[i]=sc.nextInt();
		    findPrimeNumber(arr);
			}
			
		}
		
		
	}

}
