class Solution {
    int typeOfArr(int arr[]) {
        // code here
        // Size of the array
               int n = arr.length;

               // To store the maximum element and its index
               int max = 0, index = 0, type;

               // Traverse the array to find maximum element
               // and its position
               for (int i = 0; i < n; i++) {

                   // If a new maximum is found
                   if (arr[i] > max) {

                       // Update maximum element
                       // and its index
                       max = arr[i];
                       index = i;
                   }
               }

               // Case 1:
               // If maximum element is at the beginning
               // and array is in decreasing order
               // then it is a Descending array
               if (arr[0] == max && arr[n - 2] > arr[n - 1])
                   type = 2;

               // Case 2:
               // If maximum element is at the end
               // and array is in increasing order
               // then it is an Ascending array
               else if (arr[n - 1] == max && arr[1] > arr[0])
                   type = 1;

               // Case 3:
               // Check neighbors of maximum element
               // If left neighbor is greater than right neighbor
               // then array is Ascending Rotated
               else if (arr[(n + index - 1) % n] > arr[(n + index + 1) % n])
                   type = 4;

               // Case 4:
               // Otherwise, array is Descending Rotated
               else
                   type = 3;

               // Return the type of array
               return type;
        
    }
}
