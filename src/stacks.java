import java.util.Stack;
public class stacks {
    public static void main(String[] args) {
        Stack<String> st =new Stack<String>();
        System.out.println(st.empty());//checking whether its empty or not
        st.push("Minecraft");
        st.push("Subway Surfers");
        st.push("GTA San Andreas");
        st.push("GTA Los Santos");
        //printing
        System.out.println(st);
        //lets implemet pop
        String myfavgame =st.pop();
        System.out.println(st);
        System.out.println(myfavgame);
        //
        System.out.println(st.peek());
        System.out.println(st.get(0));//indexing starts from 0 but there is a catch below
        System.out.println(st.search("GTA San Andreas"));//indexing is 1 instead of 0 even though the element position is 1st

    }
}
