package box1;
import java.util.Scanner;

public class LinearSearch {
	public static int search(int arr[], int key) {
		
		for(int i=0; i<arr.length; i++) {
			if(arr[i] == key) {
				return 1;
			}
		}
		return -1;
	}
	public static void main(String[] args) {
		
		int[] arr = {10,20,30,40,50};
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter key you want to search: ");
		int key = sc.nextInt();
		
		int res = search(arr, key);
		
		if(res != -1) {
			System.out.println(key+" is present in ");
		} else {
			System.out.println(key+" is not present in ");
		}
		
		sc.close();
	}
}
