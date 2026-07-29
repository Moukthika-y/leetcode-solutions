int differenceOfSums(int n, int m) {
    int sum,tm,num2,num1;
    sum = n*(n+1)/2;
    tm = ((n)/m);
    num2 = m*(tm*(tm+1)/2);
    num1 = sum-num2;

    return num1-num2;

}