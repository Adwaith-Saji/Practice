#include <stdio.h>
#include <stdlib.h>

#define SIZE 10

struct Node{
    int data ;
    struct Node *next;
};

struct Node *hashTable[SIZE];

int hashFunction(int key){
    return key % SIZE;
}

void insert (int key){
    int index = hashFunction(key);

    struct Node *newNode = (struct Node*)malloc(sizeof(struct Node));
    newNode->data = key;
    newNode->next = hashTable[index];

    hashTable[index]=newNode;

    printf("%d inserted at index %d\n",key,index);
}

void display (){
    int i;

    printf("Hash Table: \n");

    for(i=0;i<SIZE;i++){
        struct Node *temp = hashTable[i];

        printf("%d: ",i);

        while(temp!=NULL){
            printf("%d -> ",temp->data);
            temp=temp->next;
        }
        printf("NULL\n");
    }
}
void search(int key){
    int  index = hashFunction(key);

    struct Node *temp= hashTable[index];

    while(temp!=NULL){
        if (temp->data == key){
            printf("%d found at index %d\n", key, index);
            return;
        }
        temp=temp->next;
    }
    printf("%d not found\n", key);
}

// Main function
int main() {
    int choice, key;

    while (1) {
        printf("\n1. Insert\n");
        printf("2. Display\n");
        printf("3. Search\n");
        printf("4. Exit\n");

        printf("Enter choice: ");
        scanf("%d", &choice);

        switch (choice) {
            case 1:
                printf("Enter value: ");
                scanf("%d", &key);
                insert(key);
                break;

            case 2:
                display();
                break;

            case 3:
                printf("Enter value to search: ");
                scanf("%d", &key);
                search(key);
                break;

            case 4:
                exit(0);

            default:
                printf("Invalid choice\n");
        }
    }

    return 0;
}