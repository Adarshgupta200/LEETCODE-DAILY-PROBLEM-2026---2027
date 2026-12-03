import java.util.*;
class SortItemsbyGroupsRespectingDependencies {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {

        for(int i=0;i<n;i++){
            if(group[i]==-1){
                group[i]=m++;
            }
        }

        List<List<Integer>> g=new ArrayList<>();
        List<List<Integer>> a=new ArrayList<>();

        for(int i=0;i<m;i++){
            g.add(new ArrayList<>());
        }

        for(int i=0;i<n;i++){
            a.add(new ArrayList<>());
        }

        int[] gd=new int[m];
        int[] ad=new int[n];

        for(int i=0;i<n;i++){
            for(int x:beforeItems.get(i)){
                if(group[x]==group[i]){
                    a.get(x).add(i);
                    ad[i]++;
                }
                else{
                    g.get(group[x]).add(group[i]);
                    gd[group[i]]++;
                }
            }
        }

        List<Integer> gl=topo(g,gd);
        List<Integer> al=topo(a,ad);

        if(gl.size()!=m || al.size()!=n){
            return new int[0];
        }

        List<List<Integer>> list=new ArrayList<>();

        for(int i=0;i<m;i++){
            list.add(new ArrayList<>());
        }

        for(int x:al){
            list.get(group[x]).add(x);
        }

        int[] ans=new int[n];
        int k=0;

        for(int x:gl){
            for(int y:list.get(x)){
                ans[k++]=y;
            }
        }

        return ans;
    }

    public List<Integer> topo(List<List<Integer>> graph,int[] indegree){

        Queue<Integer> q=new LinkedList<>();
        List<Integer> ans=new ArrayList<>();

        for(int i=0;i<indegree.length;i++){
            if(indegree[i]==0){
                q.add(i);
            }
        }

        while(!q.isEmpty()){
            int x=q.poll();
            ans.add(x);

            for(int y:graph.get(x)){
                indegree[y]--;

                if(indegree[y]==0){
                    q.add(y);
                }
            }
        }

        return ans;
    }
    public static void main(String[] args) {
      SortItemsbyGroupsRespectingDependencies solution = new SortItemsbyGroupsRespectingDependencies();
      int n = 8;   
    int m = 2;
    int[] group = { -1, -1, 1, 0, 0, 1, 0, -1 };
      List<List<Integer>> beforeItems = new ArrayList<>();
      beforeItems.add(Arrays.asList());
      beforeItems.add(Arrays.asList(6));
      beforeItems.add(Arrays.asList(5));
      beforeItems.add(Arrays.asList(6));
      beforeItems.add(Arrays.asList(3, 6));
      beforeItems.add(Arrays.asList());
      beforeItems.add(Arrays.asList());
      beforeItems.add(Arrays.asList());

      int[] result = solution.sortItems(n, m, group, beforeItems);
      System.out.println(Arrays.toString(result));  
    }
}