public class SumOfPositiveAndNegativeInArray {
	
	public static int[] sumOfPositiveAndNegative(int inputArr[]){
		int positiveSum = 0;
		int negativeSum = 0;
		
		for(int i=0; i<inputArr.length; i++){
			if(inputArr[i]>0){
				positiveSum = positiveSum + inputArr[i];
			}
			
			else {
				negativeSum = negativeSum + inputArr[i];
			}
		}
		int output[] = {positiveSum,negativeSum};
		return output;
	}
	
	public static void main(String args[]){
		 int myArr[] = {5,4,-2,-6,2,-5,8,9,-7};
		 int data[] = sumOfPositiveAndNegative(myArr);
		 System.out.println(data[0]+" "+data[1]);
		
	}
}

