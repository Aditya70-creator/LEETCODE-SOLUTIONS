bool isPalindrome(int x){
    char str[15],rev[15];
    sprintf(str, "%d",x);
    int l=strlen(str);
    for(int i=0;i<l;i++){
        rev[i]=str[l-1-i];
    }
    rev[l]='\0';
    if(strcmp(str,rev)==0)
        return true;
    else
        return false;
}