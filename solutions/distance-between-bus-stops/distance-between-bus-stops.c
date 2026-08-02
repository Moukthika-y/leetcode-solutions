

int distanceBetweenBusStops(int* dist, int n, int st, int end){

  int psa[n+1];

    psa[0] = 0;

    for (int i = 0; i<n; i++) {
        psa[i + 1] = psa[i] + dist[i];
    }


    int cw;

    if (st<=end)
        cw = psa[end] - psa[st];
    else
        cw = psa[n] - psa[st] + psa[end];

    int acw = psa[n] - cw;

    if (cw<acw)
        return cw;
    else
        return acw;
}