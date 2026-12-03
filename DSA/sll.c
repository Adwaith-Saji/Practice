#include <stdio.h>
#include <stdlib.h>

struct Node {
    int data;
    struct Node *next;
};

struct Node *head = NULL;

void create(){
    struct Node *newnode,*temp;
    int n,i;
    
    printf("Enter the number of Nodes");
    scanf("%d", &n);

    for(i = 0 ; i<n ; i++){
        newnode = (struct Node*)malloc(sizeof(struct Node));
        printf("Enter the data :");
        scanf("%d",& newnode->data);

        newnode->next = NULL;

        if(head==NULL){
            head = newnode;
        }
        else{
            temp = head;

            while(temp->next != NULL){
                temp=temp->next;
            }
            temp->next=newnode;
        }
    }
}
//display
void display(){
    struct Node *temp;
    
    if(head==NULL){
        printf("List is empty");
        return;
    }
    temp = head;
    while(temp->next != NULL){
        printf("%d->",temp->data);
        temp=temp->next;
    }
    printf("NULL\n");
}
//insert at beginning
void insertBeg(){
    struct Node *newnode = (struct node*)malloc(sizeof(struct Node));
    print("Enter data : ");
    scanf("%d",newnode->data);

    newnode->next = head;
    head=newnode;
}
// Insert at end
void insertEnd(){
    struct Node *newnode = (struct Node*)malloc(sizeof(struct Node));
    printf("Enter data : ");
    scanf("%d",newnode->data);

    struct Node *temp;
    newnode->next=NULL;


    if(head == NULL){
        head = newnode;
    }
    else{
        temp=head;
        while(temp->next != NULL){
            temp=temp->next;
        }
        temp->next = newnode;
    }
}
// Insert at a specific position (1-based)
void insertPosition (){
    struct Node *newnode,*temp;
    int  pos,i;

    printf("Enter position :");
    scanf("%d",&pos);

    if (pos<1){
        printf("InVAlid position\n");
        return;
    }
    if(pos == 1){
        insertBeg();
        return;
    }
    temp=head;
    for(i=1; i<pos-1 && temp != NULL;i++){
        temp=temp->next;
    }
    if(temp==NULL){
        printf("Invalid position\n");
        return;
    }
    newnode = (struct node*)malloc(sizeof(struct Node));
    printf("Enter data: ");
    scanf("%d", &newnode->data);
    newnode->next = temp->next;
    temp->next = newnode;

}