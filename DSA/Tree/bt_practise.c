#include <stdio.h>
#include <stdlib.h>

struct Node{
    int data;
    struct Node *left;
    struct Node *right;    
};

struct Node *createNode(int data){
    struct Node *newNode = (struct Node*)malloc(sizeof(struct Node));

    newNode->data=data;
    newNode->left=NULL;
    newNode->right=NULL;

    return newNode;
}

struct Node *createTree(){
    int data;

    printf("Enter the node(-1 for no node) : ");
    scanf("%d",&data);

    if(data==-1)
        return NULL;
    
    struct Node *root=createNode(data);

    printf("Enter the left child of %d:",&data);
    root->left=createTree();
    
    printf("Enter the right child of %d:",&data);
    root->right=createTree();

    return root;
}
//INORDER
void inorder(struct Node *root){
    if (root==NULL)
        return;
    inorder(root->left);
    printf("%d",root->data);
    inorder(root->right);
}

//PREORDER
void preorder(struct Node *root){
    if (root==NULL)
        return;
    
    printf("%d ", root->data);
    preorder(root->left);
    preorder(root->right);
}
// POSTORDER
void postorder(struct Node* root) {
    if (root == NULL)
        return;

    postorder(root->left);
    postorder(root->right);
    printf("%d ", root->data);
}