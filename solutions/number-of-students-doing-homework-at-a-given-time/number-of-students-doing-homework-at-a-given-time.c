int busyStudent(int* s, int st, int* e, int et, int qt) {
    // int s = startTime , st = startTimeSize,e = endTime,end = endTimeSize,qt=queryTime;

    int c=0,n;
    n=st;
    for(int i=0;i<n;i++)
    {
        if(s[i]<=qt && qt<=e[i])
            c+=1;
    }
    // printf("%d",n);
    return c;
    
}