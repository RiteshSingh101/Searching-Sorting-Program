package box1;


public class BubbleSort {
	public static void main(String[] args) {
		
		int[] arr = {12,11,4,55,23,7};

		int leng = arr.length;
		
		int temp;
		
		for(int i = 1; i<leng; i++) {
			
			boolean swapped = false;
			
			for(int j = 0; j<arr.length-i; j++) {
				if(arr[j] > arr[j+1]) {
					temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1] = temp;
					
					swapped = true;
				}
			}
			if(swapped = false ) {
				break;
			}
			System.out.print(arr[i]+" ");
		}
		
	}
	
}
