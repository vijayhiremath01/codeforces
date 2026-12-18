#include <stdio.h>
#include <string.h>
#include <strings.h>

int main(void){
    int n;
    scanf("%d", &n);

    while(n--){
        char s[4];
        scanf("%s", s);

        if(strcasecmp(s, "YES") == 0){
            printf("YES\n");   // <-- added \n
        } else {
            printf("NO\n");    // <-- added \n
        }
    }

    return 0;
}