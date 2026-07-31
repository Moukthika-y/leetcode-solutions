bool isMonotonic(int* a, int n) {
bool inc=true,dec=true;
for(int i=0;i<=n-2;i++)
{
    if(a[i]==a[i+1])
        continue;
    else if(a[i]<a[i+1])
        dec=false;
    else if(a[i]>a[i+1])
        inc = false;
}
 if(inc || dec)
    return true;
else
    return false;

}