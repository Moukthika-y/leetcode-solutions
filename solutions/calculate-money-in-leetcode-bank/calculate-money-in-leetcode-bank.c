  int totalMoney(int n) {
    int w = n/7;
    int r = n%7;

    int comp_weeks = w*(2*28+(w-1)*7)/2;

    int rem_days = r*(2*(w+1)+(r-1)*1)/2;

    return comp_weeks+rem_days;

  }