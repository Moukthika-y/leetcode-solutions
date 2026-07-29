char* categorizeBox(int length, int width, int height, int mass) {
    long int l=length,b=width,h=height,m=mass;
    bool bulky = 0,heavy =0;

    if(l*b*h>=pow(10,9) || (l>=pow(10,4)||b>=pow(10,4)||h>=pow(10,4)||m>=pow(10,4) ))
        bulky = 1;
    if(m>=100)
        heavy =1;
    if (bulky && heavy) 
        return "Both";
    else if (!bulky && !heavy)
        return "Neither";
    else if(bulky && !heavy)
        return "Bulky";
    else
        return "Heavy";
}