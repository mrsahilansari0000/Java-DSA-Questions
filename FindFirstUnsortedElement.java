public class FindFirstUnsortedElement {
	
	public static int findUnsortedElement(int inputArr[]){
	
		for(int i=0; i<inputArr.length; i++){
			if(inputArr[i+1]<=inputArr[i]){
				return inputArr[i+1];
			}
		}
		return -1;
	}
	
	public static void main(String args[]){
		 int myArr[] = {1,2,4,3,5,6};
		 int data = findUnsortedElement(myArr);
		 System.out.println(data);
		
	}
}

