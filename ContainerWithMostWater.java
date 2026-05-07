package Badlao;
import java.util.Scanner;

public class ContainerWithMostWater {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of Array: ");
        int n = sc.nextInt();
        int arr[] = new int[n];

        System.out.print("Enter the elements (heights): ");
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Array is: ");
        for(int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        int left = 0, right = n - 1;
        int maxArea = 0;

        while(left < right) {
            int h = Math.min(arr[left], arr[right]);   
            int width = right - left;                  
            int area = h * width;                      
            maxArea = Math.max(maxArea, area);
            if(arr[left] < arr[right]) {
                left++;
            } else {
                right--;
            }
        }

        System.out.println("Maximum Water Container Area: " + maxArea);
    }
}
