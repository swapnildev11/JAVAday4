package Sep26;

import java.util.Scanner;
public class ReverseArray {
   
	public static void ReverseArray(int arr[]) {
		System.out.print("Simple OutPut :  ");
		for(int i=arr.length-1;i>=0;i--) {
			System.out.print(arr[i]+" ");
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of Array:");
		
		int size=sc.nextInt();
		if(size<0) {
			System.err.println("Error...Negative size");
		}
		else if(size==0) {
			System.err.println("Error...Array size is 0");
		}
		else {
			int arr[]= new int[size];
			for(int i=0;i<arr.length;i++) {
				arr[i]=sc.nextInt();
			}
			ReverseArray(arr);
			
		}
	}

}
