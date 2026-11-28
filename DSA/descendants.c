
#include <stdio.h>
#include <stdlib.h>

struct Node{
    int data;
    struct Node *left;
    struct Node *right;
};

// Create a new node
struct Node* createNode(int data){
    struct Node *newNode =
        (struct Node*)malloc(sizeof(struct Node));

    newNode->data = data;
    newNode->left = NULL;
    newNode->right = NULL;

    return newNode;
}

// Insert into BST
struct Node* insert(struct Node *root, int data){
    if (root == NULL)
        return createNode(data);

    if (data < root->data)
        root->left = insert(root->left, data);

    else if (data > root->data)
        root->right = insert(root->right, data);

    return root;
}

// Inorder traversal
void inorder(struct Node* root){
    if(root == NULL)
        return;

    inorder(root->left);
    printf("%d ", root->data);
    inorder(root->right);
}

// Find descendants
int descendants(struct Node *root, int key){

    if(root == NULL)
        return 0;

    if(root->data == key){
        inorder(root->left);
        inorder(root->right);
        return 1;
    }

    if(descendants(root->left, key) ||
       descendants(root->right, key)){
        return 1;
    }

    return 0;
}

int main(){
    struct Node *root = NULL;
    int choice, data, key;

    do{
        printf("\n\n--- BINARY SEARCH TREE ---");
        printf("\n1. Insert");
        printf("\n2. Find descendants");
        printf("\n3. Exit");

        printf("\nEnter choice: ");
        scanf("%d", &choice);

        switch (choice){
            case 1:
                printf("Enter data: ");
                scanf("%d", &data);

                root = insert(root, data);
                break;

            case 2:
                printf("Enter node to find descendants: ");
                scanf("%d", &key);

                printf("descendants: ");

                if (!descendants(root, key))
                    printf("Node not found");

                break;

            case 3:
                printf("Exiting...");
                break;

            default:
                printf("Invalid choice");
        }

    } while (choice != 3);

    return 0;
}
