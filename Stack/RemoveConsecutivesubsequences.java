import java.util.*;

public class RemoveConsecutivesubsequences {

    public static int[] remove(int[] arr) {
        int n = arr.length;
        Stack<Integer> st = new Stack<>();

        // Iterate through the array
        for (int i = 0; i < n; i++) {
            // Push element onto stack if it's different from the previous one
            if (st.isEmpty() || st.peek() != arr[i]) {
                st.push(arr[i]);
            } 
            // If current element is the same as the top of the stack
            else if (arr[i] == st.peek()) {
                // Pop if it's the last in a sequence of duplicates
                if (i == n - 1 || arr[i] != arr[i + 1]) {
                    st.pop();
                }
            }
        }

        // Create result array from the stack
        int[] res = new int[st.size()];
        int m = res.length;
        for (int i = m - 1; i >= 0; i--) {
            res[i] = st.pop();
        }

        return res;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 4, 4, 5, 6, 6, 7, 7, 8, 9, 0};
        int[] res = remove(arr);

        // Print the result
        for (int i = 0; i < res.length; i++) {
            System.out.print(res[i] + " ");
        }
    }
}
 