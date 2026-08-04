int isPrime(int n) {

    if (n < 2)
        return 0;

    for (int i = 2; i <= n / i; i++) {
        if (n % i == 0)
            return 0;
    }

    return 1;
}

int diagonalPrime(int** nums, int numsSize, int* numsColSize) {

    int maxPrime = 0;

    for (int i = 0; i < numsSize; i++) {

        // Main diagonal
        int a = nums[i][i];

        if (isPrime(a) && a > maxPrime)
            maxPrime = a;

        // Secondary diagonal
        int b = nums[i][numsSize - 1 - i];

        if (isPrime(b) && b > maxPrime)
            maxPrime = b;
    }

    return maxPrime;
}