package box1;

import java.util.Scanner;

public class BinarySearch {
	
	public static int search(int arr[], int key) {
		int low = 0;
		int high = arr.length -1;
		int mid = (low+high)/2;
		while(low<=high) {
			if(arr[mid] == key) {
				return 1;
			} else if(arr[mid] < key) {
				low = mid + 1;
			} else {
				high = mid - 1;
			}
			mid = (low+high)/2;
		}
		return -1;
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int arr[] = {10,20,30,40,50};
		
		System.out.println("Enter key: ");
		int key = sc.nextInt();
		
		int res = search(arr,key);
		
		if(res != -1) {
			System.out.println(key+" is  present in array");
		} else {
			System.out.println(key+" is not present in array");
		}
		
		sc.close();
	}
}