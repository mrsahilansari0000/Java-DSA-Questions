public class LinearSearch {
	
	public static boolean searchElement(int arr[], int target){
		for(int i=0; i<arr.length; i++){
			if(arr[i] == target){
				return true;
			}
		}
		return false;
		
	}
	
	
	public static void main(String args[]){
		 int myArr[] = {1,2,3,4,5};
		 boolean result = searchElement(myArr,2);
		 System.out.println(result);
	}
}

