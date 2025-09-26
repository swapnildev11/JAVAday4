package Sep26;

public class TwoSumArray {

	public static void main(String[] args) {
		int arr[]= {2,7,11,15};
		int sum=9;
	
		for(int i=0;i<=1;i++) {
			for(int j=0;i<arr.length;j++) {
				if(arr[j]+arr[j+1]==sum) {
					System.out.println(i+" "+j+1);
				}
			}
			
		}
		
		
	}

}
