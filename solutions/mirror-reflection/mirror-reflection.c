int mirrorReflection(int p, int q) {

    int a = p;
    int b = q;

    // Find GCD
    while (b != 0) {
        int temp = a % b;
        a = b;
        b = temp;
    }

    int p1 = p / a;
    int q1 = q / a;

    if (p1 % 2 == 0)
        return 2;

    if (q1 % 2 == 0)
        return 0;

    return 1;
}