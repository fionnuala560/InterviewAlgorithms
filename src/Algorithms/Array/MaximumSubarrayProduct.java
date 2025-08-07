package Algorithms.Array;

public class MaximumSubarrayProduct {
    /*
    Given an array arr[] consisting of positive, negative, and zero values,
    find the maximum product that can be obtained from any contiguous subarray of arr[].

    e.g. Input: arr[] = [-2, 6, -3, -10, 0, 2]
         Output: 180
         Explanation: The subarray with maximum product is [6, -3, -10] with product = 6 * (-3) * (-10) = 180.

    Approach:
    Traverse both directions
    Traverse from the start and keep track of the running product, and if the running product is greater than the max product,
    then we update the max product.
    If we encounter 0, then make the product of all elements up till now equal to 1, as multiplying by 0 will not yield a valid product.

     */

    static int maxProduct(int[] arr){
        int n = arr.length;
        int maxProd = Integer.MIN_VALUE;

        // leftToRight to store product from left to right
        int leftToRight = 1;

        // rightToLeft to store product from right to left
        int rightToLeft = 1;

        for (int i = 0; i < n; i++) {
            if(leftToRight == 0) {
                leftToRight = 1; // Reset product if it becomes 0
            }
            if (rightToLeft == 0) {
                rightToLeft = 1; // Reset product if it becomes 0
            }

            // calculate product from index left to right
            leftToRight *= arr[i];

            // calculate product from index right to left
            int j = n - 1 - i;
            rightToLeft *= arr[j];
            maxProd = Math.max(leftToRight, Math.max(rightToLeft, maxProd));
        }

        return maxProd;
    }

    public static void main(String[] args){
        int[] arr = {-2, 6, -3, -10, 0, 2};
        System.out.println("Maximum Subarray Product: " + maxProduct(arr));
    }
}
