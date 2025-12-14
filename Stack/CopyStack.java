import java.util.Stack;
import java.util.Scanner;
public class CopyStack {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Integer> st = new Stack<>();
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);
        st.push(6);
        System.out.println(st);
       // reverse order
       Stack<Integer> newstack= new Stack<>();
       while(st.size()>0){
    //    int x= st.peek();
    //    newstack.push(x);
    //    st.pop();
    newstack.push(st.pop());  

       }
       
       Stack<Integer>  stack3=new Stack<>();
       while(newstack.size()>0){
        stack3.push(newstack.pop());
       }
       System.out.println(stack3);
    }
} 