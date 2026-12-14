public class AverageArrayElement {
	
	public static double toAverage(int arr[]){
		 double average = 0.0;
		 int sum = 0;
		 for(int i : arr){
			 sum = sum + i;
			 
		 }
		 int size = arr.length;
		 average = sum/size;
		 return average;
	}
	
	
	
	public static void main(String args[]){
		 int myArr[] = {1,2,3,4,5};
		 System.out.println(toAverage(myArr));
	}
}

