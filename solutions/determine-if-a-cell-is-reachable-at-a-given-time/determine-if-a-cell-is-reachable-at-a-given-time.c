bool isReachableAtTime(int sx, int sy, int fx, int fy, int t){
    int dx = fabs(fx-sx);
    int dy = fabs(fy-sy);

    int minTime = fmax(dx,dy);

    if(sx==fx && sy==fy)
        return t!=1;
    return t>=minTime;
}