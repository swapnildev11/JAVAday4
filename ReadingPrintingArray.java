package Sep26;

//Que 1 : Reading And Printing Array.

//====================================
//
//-> Write a java program to create an new array using new keyword and store the N elements into the array
//   using for loop and print the array elements using following ways:
// 
//   1) for loop
//   2) for each loop
//   3) Arrays.toString() method.
//
//-> Follow the below given requirments To devlop this program .....
//
//
//STEP 1 : Create ReadAndPrintArray class.
//
//STEP 2 : In ReadAndPrintArray class create 3 methods like below
//
//         -> public static void usingForLoop(int arr[]) : this method will print array values using for loop
//
//         -> public static void usingForEachLoop(int arr[]) : this method will print array values using for_each loop
//
//         -> public static void usingArraysToString(int arr[]) : this method will print array values using Arrays.toString() method.
//
//         
//STEP 3 : Create main method in same to test above 3 methods.
//         in main method perform following operations :
//
//         1) Read the N size of array from user and based on N size create the new array using new keyword.
//
//         2) Read N elements from user and store into the array using loop.
//
//         3) Call above 3 methods by passing array object and see the working of for loop, for_each loop and Arrays.toString() method.
//
//
//Conditions :
//------------
//         if N<0 then print message "Error...Negative size"
//         if N==0 then print message "Error...Array size is 0"
//         if array == null then print "Error...Array object is null"
//
//
//TEST CASE 1 :
//-------------
//sample input :  N = -5
//sample output : Error...Negative size
//
//
//TEST CASE 2 :
//-------------
//sample input :  N = 0
//sample output : Error...Array size is 0
//
//
//TEST CASE 3 :
//-------------
//sample input :  N = 5
//                int arr[N];
//                arr[]=null;
//
//sample output : Error...Array object is null
//
//
//TEST CASE 4 :
//-------------
//sample input :  N = 5
//                int arr[N];
//                arr[]= {1,2,3,4,5}
//
//sample output : Using for loop  : 1 2 3 4 5
//                Using for each  : 1 2 3 4 5
//                Using Arrays.toString() : [1, 2, 3, 4, 5]

import java.util.Scanner;
import java.util.Arrays;

public class ReadingPrintingArray {

	public static void usingForLoop(int arr[]) {
		System.out.print("Using for loop  : ");
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
		}
	}

	public static void usingArraytoString(int arr[]) {
		System.out.print("\nUsing Arrays.toString() : ");
		System.out.print(Arrays.toString(arr));

	}
	
	public static void usingForEach(int arr[]) {
		System.out.print("\nUsing for each loop : ");
		for (int i : arr) {
			System.out.print(i + " ");
		}
	}

	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of Array:");
		int size = sc.nextInt();
		if (size < 0) {
			System.err.println("Error...Negative size");
		} else if (size == 0) {
			System.err.println("Error...Array size is 0");
		} else {
			int arr[] = new int[size];//{0,0,0}
			System.out.println("Enter the Array Element");
			for (int i = 0; i < arr.length; i++) {
				
			 arr[i]=sc.nextInt();
			}
			usingForLoop(arr);
			usingArraytoString(arr);
			usingForEach(arr);
		}
	}
}
