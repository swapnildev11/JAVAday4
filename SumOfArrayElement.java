package Sep26;
import java.util.Scanner;
public class SumOfArrayElement {

	
	public static void sumOfArrayElement(int arr[]) {
		int sum=0;
		for(int i=0;i<arr.length;i++) {
			sum+=arr[i];
		}
		System.out.println("Sum of Array is: "+sum);
	}
	
	public static void main(String agrs[]) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Size of Array : ");
		int size=sc.nextInt();
		if(size<0) {
			System.err.println("Error...Negative size");
		}
		else if(size==0) {
			System.err.println("Error...Array size is 0");
		}
		else {
			int arr[]=new int[size];
			System.out.println("Enter the Array Element:");
			for(int i=0;i<arr.length;i++) {
				arr[i]=sc.nextInt();
			}
			sumOfArrayElement(arr);
		}
	}
}
