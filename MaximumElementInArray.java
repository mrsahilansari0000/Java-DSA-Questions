public class MaximumElementInArray {
	
	public static int findMaxElement(int inputArr[]){
		int max = inputArr[0];
		for(int i=0; i<inputArr.length; i++){
			if(inputArr[i]>max){
				max = inputArr[i];
			}
		}
		return max;
	}
	
	public static void main(String args[]){
		 int myArr[] = {10,2,3,4,5};
		 System.out.println(findMaxElement(myArr));
		
	}
}

