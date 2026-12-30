#include <stdio.h>
#include <stdlib.h>
#include <time.h>
#include <string.h>

#define MAX_DISCS 128
#define LINE_LEN 100

int main() {
    srand(time(NULL)); // seed with current time

    int numDiscsWanted;
    printf("How many discs do you want? \n");
    scanf("%d", &numDiscsWanted);

    char discList[MAX_DISCS][LINE_LEN];

    FILE *fptr = fopen("disclist.txt", "r");
    int count = 0;
    while(count < MAX_DISCS && fgets(discList[count],LINE_LEN, fptr)) {
        count++;
    }
    fclose(fptr); // CLOSE THE JOHN

    // shuffle using fisher-yates
    int j;
    char tmp[LINE_LEN];
    for(int i = count -1; i > 0; i--){
        j = rand() % (i + 1);
        strcpy(tmp, discList[j]);
        strcpy(discList[j], discList[i]);
        strcpy(discList[i], tmp);
    }

    printf("%s\n", "List of discs to use: ");
    for (int j = 0; j < numDiscsWanted; j++) {
        printf("%s", discList[j]);
    }

    return 0;
}