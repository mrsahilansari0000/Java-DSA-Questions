public class SwapAlternativeElementInArray {
	
	public static int[] swapAlternativeElement(int inputArr[]){
		int finalArr[];
		for(int i=0; i<inputArr.length; i=i+2){
			int temp = inputArr[i];
			inputArr[i] = inputArr[i+1];
			inputArr[i+1] = temp;
		}
	
		return inputArr;
	}
	
	public static void main(String args[]){
		 int myArr[] = {1,2,4,3,5,6};
		 int data[] = swapAlternativeElement(myArr);
		 for(int value : data){
			System.out.println(value);
		 }
		
	}
}

