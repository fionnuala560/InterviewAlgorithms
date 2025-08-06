package Algorithms.Array;
import java.util.Arrays;

import static Algorithms.Array.FindMissingNumber.FindMissingNumberOptionOne.missingNum;
import static Algorithms.Array.FindMissingNumber.FindMissingNumberOptionTwo.missingNum2;

public class FindMissingNumber {
    /*
        Find Missing Number in an Array
        e.g.
        Input: arr[] = [8, 2, 4, 5, 3, 7, 1]
        Output: 6
        Explanation: All the numbers from 1 to 8 are present except 6.
     */
    static class FindMissingNumberOptionOne{
        /*
        Approach:
        Use a hash array to track the presence of each number from 1 to n in the input array.
        It first initialises a hash array to store the frequency of each element.
        Then, it iterates through the hash array to find the number that is missing i.e. the one with a frequency of 0.

        Performing hash[arr[i]]++ allows us to mark the presence of each number in the input array
        e.g. arr[0] = 8 will increment hash[8] by 1, indicating that 8 is present in the input array.
        hash starts off as [0,0,0,0,0,0,0,0,0,0]
        After processing the input array, it becomes:
        arr[0] = 8 → hash[8]++ → hash = [0, 0, 0, 0, 0, 0, 0, 0, 1]
        arr[1] = 2 → hash[2]++ → hash = [0, 0, 1, 0, 0, 0, 0, 0, 1]
        arr[2] = 4 → hash[4]++ → hash = [0, 0, 1, 0, 1, 0, 0, 0, 1]
        arr[3] = 5 → hash[5]++ → hash = [0, 0, 1, 0, 1, 1, 0, 0, 1]
        arr[4] = 3 → hash[3]++ → hash = [0, 0, 1, 1, 1, 1, 0, 0, 1]
        arr[5] = 7 → hash[7]++ → hash = [0, 0, 1, 1, 1, 1, 0, 1, 1]
        arr[6] = 1 → hash[1]++ → hash = [0, 1, 1, 1, 1, 1, 0, 1, 1]

        Since the input array starts at 1, hash[0] remains 0 throughout the process.
        Finally, it checks each index of the hash array from 1 to n to find the first index with a value of 0, which indicates the missing number.

        Note: this solution will only work for a list of numbers starting with 1, you can't do e.g. [23,25,26,27]
        This is because the hash array is created with a size of n+1, where n is the length of the input array plus one.
     */
        public static int missingNum(int[] arr) {
            int n = arr.length + 1;

            // Create hash array of size n+1
            int[] hash = new int[n + 1];

            // Store frequencies of elements
            for (int i = 0; i < n - 1; i++) {
                hash[arr[i]]++;
            }

            // Find the missing number
            for (int i = 1; i <= n; i++) {
                if (hash[i] == 0) {
                    return i;
                }
            }
            return -1;
        }
    }

    static class FindMissingNumberOptionTwo {
        /*
        Approach:
        Use the sum of n terms formula
        */

        public static int missingNum2(int[] arr) {
            long n = arr.length + 1;

            // Calculate the sum of array elements
            long sum = 0;
            for (int i = 0; i < arr.length; i++) {
                sum += arr[i];
            }

            // Use long for expected sum to avoid overflow
            long expSum = n * (n + 1) / 2;

            // Return the missing number
            return (int)(expSum - sum);
        }
    }



    public static void main(String[] args) {

        // Using Option One
        int[] arr = {8, 2, 4, 5, 3, 7, 1};
        int res = missingNum(arr);
        System.out.println(res);

        // Using Option Two
        int[] arr2 = {1, 2, 3, 5};
        System.out.println(missingNum2(arr2));
    }
}
