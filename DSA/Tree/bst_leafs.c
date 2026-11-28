#include <stdio.h>
#include <stdlib.h>

struct Node{
    int data;
    struct Node *left;
    struct Node *right;
};
int lc=0;
struct Node* createNode(int data) {
    struct Node* newNode = (struct Node*)malloc(sizeof(struct Node));

    newNode->data = data;
    newNode->left = NULL;
    newNode->right = NULL;

    return newNode;
}

struct Node* insert(struct Node* root, int data) {
    if (root == NULL)
        return createNode(data);

    if (data < root->data)
        root->left = insert(root->left, data);

    else if (data > root->data)
        root->right = insert(root->right, data);

    return root;
}
//-------------------------------------------------------------------
void countLeaf(struct Node *root){
    if (root == NULL)
        return;

    if (root->left == NULL && root->right == NULL)
        lc++;

    countLeaf(root->left);
    countLeaf(root->right);
}













int main() {

    struct Node* root = NULL;
    int choice, data;

    while (1) {

        printf("\n\n--- BINARY SEARCH TREE ---");
        printf("\n1. Insert");
        printf("\n2. Search");
        printf("\n3. Inorder");
        printf("\n4. Preorder");
        printf("\n5. Postorder");
        printf("\n6. Delete");
        printf("\n7. Exit");

        printf("\nEnter choice: ");
        scanf("%d", &choice);

        switch (choice) {

            case 1:
                printf("Enter data: ");
                scanf("%d", &data);

                root = insert(root, data);
                break;

            case 2:
                printf("Enter data to search: ");
                scanf("%d", &data);

                if (search(root, data) != NULL)
                    printf("Element found");
                else
                    printf("Element not found");

                break;

            case 3:
                printf("Inorder: ");
                inorder(root);
                break;

            case 4:
                printf("Preorder: ");
                preorder(root);
                break;

            case 5:
                printf("Postorder: ");
                postorder(root);
                break;

            case 6:
                printf("Enter data to delete: ");
                scanf("%d", &data);

                root = deleteNode(root, data);
                break;

            case 7:
                exit(0);

            default:
                printf("Invalid choice");
        }
    }

    return 0;
}