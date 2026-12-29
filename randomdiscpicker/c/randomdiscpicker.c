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

    char randDiscList[numDiscsWanted][LINE_LEN];
    char discList[MAX_DISCS][LINE_LEN];

    FILE *fptr = fopen("disclist.txt", "r");
    int count = 0;
    while(count < MAX_DISCS && fgets(discList[count],LINE_LEN, fptr)) {
        count++;
    }
    fclose(fptr); // CLOSE THE JOHN

    for(int i = 0; i < numDiscsWanted; i++){
        int x = rand() % count; // 0 to number of discs
        strcpy(randDiscList[i], discList[x]);
    }

    printf("%s\n", "List of discs to use: ");
    for (int j = 0; j < numDiscsWanted; j++) {
        printf("%s\n", randDiscList[j]);
    }

    return 0;
}