int minOperations(int* nums, int numsSize) {

    int max = nums[0];

    for (int i = 1; i < numsSize; i++) {
        if (nums[i] > max)
            max = nums[i];
    }

    int* freq = calloc(max + 1, sizeof(int));

    for (int i = 0; i < numsSize; i++) {
        freq[nums[i]]++;
    }

    int operations = 0;

    for (int i = 0; i <= max; i++) {

        if (freq[i] == 1) {
            free(freq);
            return -1;
        }

        if (freq[i] > 1) {
            operations += freq[i] / 3;

            if (freq[i] % 3 != 0)
                operations++;
        }
    }

    free(freq);

    return operations;
}