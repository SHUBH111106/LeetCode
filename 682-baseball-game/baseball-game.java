class Solution {
    public int calPoints(String[] se) {
        Stack<Integer> st = new Stack<>();
        for(int i = 0 ; i < se.length ; i++){
            String s = se[i];
            if(s.equals("C")) st.pop();
            else if(s.equals("D")){
                st.push(st.peek()*2);
            }
            else if(s.equals("+")){
                int a = st.pop();
                int b = st.peek();
                st.push(a);
                st.push(a+b);
            }
            else st.push(Integer.parseInt(s));
        }
        int sum = 0;
        while(!st.isEmpty()){
            sum += st.pop();
        }
        return sum;
    }
}