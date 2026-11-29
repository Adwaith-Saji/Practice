
#include <stdio.h>

#define SIZE 10

int hashTable[SIZE];

// Initialize hash table
void initialize() {
    for (int i = 0; i < SIZE; i++) {
        hashTable[i] = -1;
    }
}

// Hash function
int hashFunction(int key) {
    return key % SIZE;
}

// Insert element using linear probing
void insert(int key) {
    int index = hashFunction(key);
    int i = 0;

    while (i < SIZE) {
        int newIndex = (index + i) % SIZE;

        if (hashTable[newIndex] == -1) {
            hashTable[newIndex] = key;
            printf("%d inserted at index %d\n", key, newIndex);
            return;
        }

        i++;
    }

    printf("Hash table is full!\n");
}

// Search element
void search(int key) {
    int index = hashFunction(key);
    int i = 0;

    while (i < SIZE) {
        int newIndex = (index + i) % SIZE;

        if (hashTable[newIndex] == -1) {
            break;
        }

        if (hashTable[newIndex] == key) {
            printf("%d found at index %d\n", key, newIndex);
            return;
        }

        i++;
    }

    printf("%d not found\n", key);
}

// Display hash table
void display() {
    printf("\nHash Table:\n");

    for (int i = 0; i < SIZE; i++) {
        printf("%d -> %d\n", i, hashTable[i]);
    }
}

// Main function
int main() {
    int choice, key;

    initialize();

    while (1) {
        printf("\n1. Insert\n");
        printf("2. Search\n");
        printf("3. Display\n");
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
                printf("Enter value to search: ");
                scanf("%d", &key);
                search(key);
                break;

            case 3:
                display();
                break;

            case 4:
                return 0;

            default:
                printf("Invalid choice!\n");
        }
    }

    return 0;
}
