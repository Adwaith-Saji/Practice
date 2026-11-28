
#include <stdio.h>
#include <stdlib.h>

struct Node {
    int data;
    struct Node *left, *right;
};

struct Node* createNode(int data) {
    struct Node *newNode = malloc(sizeof(struct Node));

    newNode->data = data;
    newNode->left = NULL;
    newNode->right = NULL;

    return newNode;
}

// Find ancestors
int ancestors(struct Node *root, int key) {

    if (root == NULL)
        return 0;

    if (root->data == key)
        return 1;

    if (ancestors(root->left, key) ||
        ancestors(root->right, key)) {

        printf("%d ", root->data);
        return 1;
    }

    return 0;
}

int main() {

    struct Node *root = createNode(10);

    root->left = createNode(20);
    root->right = createNode(30);

    root->left->left = createNode(40);
    root->left->right = createNode(50);

    root->right->left = createNode(60);
    root->right->right = createNode(70);

    int key;

    printf("Enter the node: ");
    scanf("%d", &key);

    printf("Ancestors: ");

    if (ancestors(root, key) == 0)
        printf("Node not found");

    return 0;
}
