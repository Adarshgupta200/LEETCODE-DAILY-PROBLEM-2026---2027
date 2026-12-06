import java.util.*;
class 2097ValidArrangementofPairs  {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> map = new HashMap<>();
        Map<Integer, Integer> in = new HashMap<>();
        Map<Integer, Integer> out = new HashMap<>();
        for(int[] p : pairs){
            map.computeIfAbsent(p[0], k -> new ArrayDeque<>()).add(p[1]);
            out.put(p[0], out.getOrDefault(p[0], 0) + 1);
            in.put(p[1], in.getOrDefault(p[1], 0) + 1);
        }
        int start = pairs[0][0];
        for(int node:out.keySet()){
            if(out.get(node)-in.getOrDefault(node, 0)==1){
                start = node;
                break;
            }
        }
        Deque<Integer> stack = new ArrayDeque<>();
        List<Integer> ans=new ArrayList<>();
        stack.push(start);
        while(!stack.isEmpty()){
            int curr = stack.peek();
            Deque<Integer> neighbors=map.get(curr);
            if (neighbors != null&&!neighbors.isEmpty()){
                stack.push(neighbors.pop());
            }else{
             ans.add(stack.pop());
            }
        }
        int n = pairs.length;
        int[][] res=new int[n][2];

        for(int i = 0; i < n; i++){
            res[i][0] = ans.get(n - i);
            res[i][1] = ans.get(n -1- i);
        }
        return res;
    }
    public static void main(String[] args) {
        2097ValidArrangementofPairs solution = new 2097ValidArrangementofPairs();
        int[][] pairs = {{5,1},{4,5},{11,9},{9,4}};  
        int[][] result = solution.validArrangement(pairs); 
        System.out.println("Valid arrangement of pairs:");
        for (int[] pair : result) {
            System.out.println(Arrays.toString(pair));
        }
    }
}