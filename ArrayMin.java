package Badlao;
import java.util.Scanner;
public class ArrayMin {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n;
		System.out.print("Enter the size of Array: ");
		n = sc.nextInt();
		int arr[] = new int[n];
		System.out.print("Enter the elements: ");
		for(int i=0;i<arr.length;i++) {
			arr[i] = sc.nextInt();
		}
		System.out.print("Array is: ");
		for(int i =0 ; i<arr.length;i++) {
			System.out.print(arr[i] + " ");
		}
		int min = arr[0];
		for(int i = 1; i<arr.length;i++) {
			if(arr[i] < min) {
				min = arr[i];
			}
		}
		System.out.print("\nMinimum elements is: " + min);
	}

}
