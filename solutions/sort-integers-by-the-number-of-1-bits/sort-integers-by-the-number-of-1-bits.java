class Solution {
    int set(int n) {
        int c = 0;

        while(n > 0) {
            n = n & (n - 1);
            c++;
        }

        return c;
    }

    public int[] sortByBits(int[] arr) {

        for(int i = 0; i < arr.length; i++) {

            int m = i;

            for(int j = i + 1; j < arr.length; j++) 
                if(set(arr[j]) < set(arr[m]) ||
                  (set(arr[j]) == set(arr[m]) && arr[j] < arr[m])) 

                    m = j;

            int t = arr[m];
            arr[m] = arr[i];
            arr[i] = t;
        }

        return arr;
    }
}