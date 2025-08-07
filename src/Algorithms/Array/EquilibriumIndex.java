package Algorithms.Array;

public class EquilibriumIndex {
    /*
    Given an array arr[] of size n, the task is to return an equilibrium index of the array if it exists, or -1 if it doesn't
    An equilibrium index is an index i such that the sum of elements at lower indexes is equal to the sum of elements at higher indexes.
    e.g.
    Input: arr[] = [1, 2, 0, 3]
    Output: 2
    Explanation: The sum of left of index 2 is 1 + 2 = 3 and sum on right of index 2 is 3.

    Approach:
    Running prefix sum and suffix sum
    Using prefix sum and suffix sum variables. The idea is that instead of storing the prefix sum and suffix sum for each element in an array, we can simply use the fact that
    PrefixSum(arr[0 : pivot - 1]) + arr[pivot] + SuffixSum[pivot + 1: n - 1] = ArraySum
    so, SuffixSum[pivot + 1: n - 1] = ArraySum - PrefixSum(arr[0 : pivot - 1])
     */

    static int equilibriumPoint(int[] arr) {
        int prefSum = 0, total = 0;

        // Calculate the array sum
        for (int ele : arr) {
            total += ele;
        }

        // Iterate pivot over all the elements of the array
        for (int pivot = 0; pivot < arr.length; pivot++) {
            int suffSum = total - prefSum - arr[pivot];
            if (prefSum == suffSum) {
                return pivot;
            }
            prefSum += arr[pivot];
        }

        // There is no equilibrium point
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {1, 7, 3, 6, 5, 6};

        System.out.println(equilibriumPoint(arr));
    }
}
