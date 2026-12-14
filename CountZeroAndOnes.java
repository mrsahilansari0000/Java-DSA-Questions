public class CountZeroAndOnes {
	
	public static int[] countZeroAndOnes(int inputArr[]){
		int countOne = 0;
		int countZero = 0;
		
		for(int i=0; i<inputArr.length; i++){
			if(inputArr[i]>0){
				countOne = countOne + 1;
			}
			
			else {
				countZero = countZero + 1;
			}
		}
		int output[] = {countOne,countZero};
		return output;
	}
	
	public static void main(String args[]){
		 int myArr[] = {1,0,1,0,1,0,1,0,1,0,1};
		 int data[] = countZeroAndOnes(myArr);
		 System.out.println(data[0]+" "+data[1]);
		
	}
}

