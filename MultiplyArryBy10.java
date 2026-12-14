public class MultiplyArryBy10 {
	
	public static int[] multiplyBy10(int arr[]){
		
		int size = arr.length;
		int newArr[] = new int[size];
		
		 for(int i=0; i<arr.length; i++){
			 int oldElement = arr[i];
			 int newElement = oldElement*10;
			 newArr[i] = newElement;
		 }
		 
		 return newArr;
	}
	
	
	public static void main(String args[]){
		 int myArr[] = {1,2,3,4,5};
		 int newMyArr[] =  multiplyBy10(myArr);
		 for(int data : newMyArr){
			 System.out.println(data);
		 }
	}
}

