/* Structure of linked list Node
class Node{
    int data;
    Node next;

    Node(int x){
        data = x;
        next = null;
    }
}
*/
class Solution {
    public Node addOne(Node head) {
        head=reverselinkedlist(head);
        Node curr=head;
        int carrry=1;
        
        while(curr!=null){
            int nodevalue=curr.data;
            int sum=carrry+nodevalue;
            int digit=sum%10;
            
            curr.data=digit;
            carrry=sum/10;
            if(curr.next==null && carrry>0){
                curr.next=new Node(carrry);
                carrry=0;
            }
            curr=curr.next;
        }
        head=reverselinkedlist(head);
        return head;
        
    }
    public Node reverselinkedlist(Node head){
        Node prev=null;
        Node curr =head;
        while(curr!=null){
            Node forward =curr.next;
            
            curr.next=prev;
            prev=curr;
            curr=forward;
            
        }
     return prev;   
    }
}