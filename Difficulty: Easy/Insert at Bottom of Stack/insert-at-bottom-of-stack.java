class Solution {
    public Stack<Integer> insertAtBottom(Stack<Integer> st, int x) {
        // code here
         insertAtBottttom(st,x);
         return st;
    }
    public static void  insertAtBottttom(Stack<Integer> st, int x){
        if (st.empty()){
            st.push(x);
            return;
        }
        int store=st.peek();
        st.pop();
        insertAtBottttom(st,x);
        st.push(store);
    }
}