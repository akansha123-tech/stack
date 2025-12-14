import java.util.Stack;
public class DeleteElement {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(5);
        st.push(2);
        st.push(1);
        st.push(8);
        st.push(7);
       
        Stack<Integer> rt = new Stack<>();
        System.out.println(st);
        int idx= 3;

        while(st.size()>idx){
            rt.push(st.pop());
        }
        st.pop();
        while(rt.size()>0){
            st.push(rt.pop());
        }
        System.out.println(st);
    }
}
