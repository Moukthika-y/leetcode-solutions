int digitCost(int startAt, int moveCost, int pushCost, int time) {
    int digits[4];
    int len = 0;

    if (time == 0)
        digits[len++] = 0;

    while (time > 0) {
        digits[len++] = time % 10;
        time /= 10;
    }

    int total = 0;
    int pos = startAt;

    for (int i = len - 1; i >= 0; i--) {
        if (digits[i] != pos)
            total += moveCost;

        total += pushCost;
        pos = digits[i];
    }

    return total;
}

int minCostSetTime(int startAt, int moveCost, int pushCost, int targetSeconds) {
    int ans = INT_MAX;

    for (int min = 0; min <= 99; min++) {

        int sec = targetSeconds - min * 60;

        if (sec < 0 || sec > 99)
            continue;

        int time = min * 100 + sec;

        int current = digitCost(
            startAt,
            moveCost,
            pushCost,
            time
        );

        if (current < ans)
            ans = current;
    }

    return ans;
}