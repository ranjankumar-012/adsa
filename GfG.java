package Badlao;
import java.util.ArrayList;
import java.util.Collections;
class GfG {
    static ArrayList<Integer> leaders(int[] arr) {
        ArrayList<Integer> result = new ArrayList<>();
        int n = arr.length;
        int rightMax = arr[n - 1];  
        result.add(rightMax);
        for (int i = n - 2; i >= 0; i--) {
            if (arr[i] >= rightMax) {
                result.add(arr[i]);
                rightMax = arr[i];
            }
        }
        Collections.reverse(result);
        return result;
    }
    public static void main(String[] args) {
        int[] arr = { 16, 17, 4, 3, 5, 2 };
        ArrayList<Integer> result = leaders(arr);
        
        for (int res : result) {
            System.out.print(res + " ");
        }
        System.out.println();
    }
}

