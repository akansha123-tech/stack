import java.util.*;
public class BasicsStack{
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        System.out.println(st.isEmpty());
        System.out.println("size is "+ st.size());   
        st.push(1);
        System.out.println(st);
        System.out.println("size is "+ st.size());
        st.push(2);
        System.out.println(st);
        System.out.println("size is "+ st.size());
        st.push(3);
        st.push(5);
        System.out.println(st.peek());
        System.out.println(st);
        st.pop();
        System.out.println(st);
        System.out.println("size is "+ st.size());
        while(st.size() >1){
            st.pop();
        }
        System.out.println(st.peek());
    }
}
