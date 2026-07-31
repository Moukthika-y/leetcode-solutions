double angleClock(int hr, int mins) {
    float diff = fabs(hr*30+0.5*mins - mins*6);
    if ( diff> 180)
        return 360-diff;
    return diff;
        
}